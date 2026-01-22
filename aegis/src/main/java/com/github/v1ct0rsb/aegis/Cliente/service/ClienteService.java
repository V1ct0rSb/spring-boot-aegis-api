package com.github.v1ct0rsb.aegis.Cliente.service;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.github.v1ct0rsb.aegis.Cliente.dto.request.ClienteFiltroRequestDTO;
import com.github.v1ct0rsb.aegis.Cliente.dto.request.ClienteRegistroRequestDTO;
import com.github.v1ct0rsb.aegis.Cliente.dto.response.ClienteRegistroResponseDTO;
import com.github.v1ct0rsb.aegis.Cliente.dto.response.ClienteResponseDTO;
import com.github.v1ct0rsb.aegis.Cliente.exception.ClienteJaAtivoException;
import com.github.v1ct0rsb.aegis.Cliente.exception.ClienteJaExistenteCadastroException;
import com.github.v1ct0rsb.aegis.Cliente.exception.ClienteJaInativoException;
import com.github.v1ct0rsb.aegis.Cliente.exception.ClienteNaoEncontradoException;
import com.github.v1ct0rsb.aegis.Cliente.mapper.ClienteMapper;
import com.github.v1ct0rsb.aegis.Cliente.repository.ClienteRepository;
import com.github.v1ct0rsb.aegis.Incidente.dto.request.IncidenteRegistroRequestDTO;
import com.github.v1ct0rsb.aegis.Incidente.dto.response.IncidenteRegistroResponseDTO;
import com.github.v1ct0rsb.aegis.Incidente.dto.response.IncidenteResponseDTO;
import com.github.v1ct0rsb.aegis.Incidente.mapper.IncidenteMapper;
import com.github.v1ct0rsb.aegis.Incidente.repository.IncidenteRepository;
import com.github.v1ct0rsb.aegis.Operador.entity.enums.TipoOperadorEnum;
import com.github.v1ct0rsb.aegis.Operador.producer.OperadorProducer;
import com.github.v1ct0rsb.aegis.Operador.repository.OperadorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository repository;
    private final ClienteMapper mapper;
    private final IncidenteMapper incidenteMapper;
    private final PasswordEncoder passwordEncoder;
    private final OperadorRepository operadorRepository;
    private final IncidenteRepository incidenteRepository;
    private final OperadorProducer producer;

    //POST -> Registrar cliente
    @Transactional
    public ClienteRegistroResponseDTO registrarCliente(ClienteRegistroRequestDTO dto) {
        if (repository.existsByCpf(dto.cpf())) {
            throw new ClienteJaExistenteCadastroException();
        }

        var cliente = mapper.toEntity(dto);
        cliente.setSenha(passwordEncoder.encode(dto.senha()));
        var clienteSalvo = repository.save(cliente);

        return mapper.toRegistroResponse(clienteSalvo);
    }


    //Patch -> Ativar o cadastro do cliente
    @Transactional
    public ClienteResponseDTO ativarCliente(UUID id) {
        var cliente = repository.findById(id)
                                .orElseThrow(ClienteNaoEncontradoException::new);

        if (Boolean.TRUE.equals(cliente.getAtivo())) {
            throw new ClienteJaAtivoException();
        }

        cliente.setAtivo(true);
        return mapper.toResponse(repository.save(cliente));
    }

    //Patch -> Desativar o cadastro do cliente
    @Transactional
    public ClienteResponseDTO desativarCliente(UUID id) {
        var cliente = repository.findById(id)
                                .orElseThrow(ClienteNaoEncontradoException::new);

        if (Boolean.FALSE.equals(cliente.getAtivo())) {
            throw new ClienteJaInativoException();
        }

        cliente.setAtivo(false);
        return mapper.toResponse(repository.save(cliente));
    }

    //GET -> Busca via paginacao
    public Page<ClienteResponseDTO> listarClientesExample(ClienteFiltroRequestDTO dto, Pageable pageable) {
        //DTO -> ENTITY
        var cliente = mapper.toFilter(dto);

        var matcher = ExampleMatcher.matchingAll()
                                    .withIgnoreNullValues()
                                    .withIgnoreCase()
                                    .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING);

        var example = Example.of(cliente, matcher);

        return repository.findAll(example, pageable)
                         .map(mapper::toResponse);
    }

    //DELETE -> Deletar Usuario
    @Transactional
    public void deletarUsuario(String cpf) {
        if (!repository.existsByCpf(cpf)) {
            throw new ClienteNaoEncontradoException();
        }

        repository.deleteByCpf(cpf);
    }

    //POST -> Criar um Incidente
    @Transactional
    public IncidenteRegistroResponseDTO criarIncidente(IncidenteRegistroRequestDTO dto, Authentication authentication) {
        String cpfLogado = authentication.getName();

        var clienteLogado = repository.findByCpfAndAtivoTrue(cpfLogado)
                                      .orElseThrow(ClienteNaoEncontradoException::new);

        var incidente = incidenteMapper.toEntity(dto);
        incidente.setCliente(clienteLogado);

        TipoOperadorEnum tipoOperadorEnum = TipoOperadorEnum.valueOf(dto.categoria()
                                                                        .name());

        var operador = operadorRepository.findFirstByTipoOperador(tipoOperadorEnum)
                                         .orElseThrow(() -> new RuntimeException(
                                             "Nenhum operador disponível para a categoria: " + dto.categoria()));
        incidente.setOperadorResponsavel(operador);

        var incidenteSalvo = incidenteRepository.save(incidente);

        producer.publishIncidenteEmail(incidenteSalvo);
        return incidenteMapper.toResponse(incidenteSalvo);
    }

    //GET -> Incidentes do cliente logado
    public List<IncidenteResponseDTO> listarIncidentes(Authentication authentication) {
        String cpfLogado = authentication.getName();
        var cliente = repository.findByCpfAndAtivoTrue(cpfLogado)
                                .orElseThrow(ClienteNaoEncontradoException::new);

        var incidenteCliente = incidenteRepository.findByClienteId(cliente.getId());

        if (incidenteCliente.isEmpty()) {
            throw new RuntimeException("Nenhum incidente encontrado para este cliente");
        }

        return incidenteCliente.stream()
                               .map(incidenteMapper::toResponseIncidente)
                               .toList();
    }
}
