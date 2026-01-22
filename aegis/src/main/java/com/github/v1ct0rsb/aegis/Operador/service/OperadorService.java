package com.github.v1ct0rsb.aegis.Operador.service;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.github.v1ct0rsb.aegis.Incidente.dto.response.IncidenteResponseDTO;
import com.github.v1ct0rsb.aegis.Incidente.mapper.IncidenteMapper;
import com.github.v1ct0rsb.aegis.Incidente.repository.IncidenteRepository;
import com.github.v1ct0rsb.aegis.Operador.dto.request.OperadorRegistroResquestDTO;
import com.github.v1ct0rsb.aegis.Operador.dto.response.OperadorResgistroResponseDTO;
import com.github.v1ct0rsb.aegis.Operador.exception.OperadorJaExistenteCadastroException;
import com.github.v1ct0rsb.aegis.Operador.exception.OperadorNaoEncontradoException;
import com.github.v1ct0rsb.aegis.Operador.mapper.OperadorMapper;
import com.github.v1ct0rsb.aegis.Operador.producer.OperadorProducer;
import com.github.v1ct0rsb.aegis.Operador.repository.OperadorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OperadorService {

    private final OperadorRepository repository;
    private final OperadorMapper mapper;
    private final PasswordEncoder passwordEncoder;
    private final OperadorProducer producer;
    private final IncidenteRepository incidenteRepository;
    private final IncidenteMapper incidenteMapper;

    //POST -> Registrar Operador
    @Transactional
    public OperadorResgistroResponseDTO registrarOperador(OperadorRegistroResquestDTO dto) {
        if (repository.existsByEmail(dto.email())) {
            throw new OperadorJaExistenteCadastroException();
        }
        var operador = mapper.toEntity(dto);
        operador.setSenha(passwordEncoder.encode(dto.senha()));

        var operadorSalvo = repository.save(operador);

        producer.publishMessageEmail(operadorSalvo);

        return mapper.toRegistroResponse(operadorSalvo);
    }

    //GET
    @Transactional
    public List<IncidenteResponseDTO> listarIncidentes(Authentication authentication) {
        String emailLogado = authentication.getName();

        var operador = repository.findByEmail(emailLogado)
                                 .orElseThrow(OperadorNaoEncontradoException::new);

        var incidentesOperador = incidenteRepository.findByOperadorResponsavelId(operador.getId());

        if (incidentesOperador.isEmpty()) {
            throw new RuntimeException("Nenhum incidente encontrado para este operador");
        }

        // Mapeia todos os incidentes para DTO
        return incidentesOperador.stream()
                                 .map(incidenteMapper::toResponseIncidente)
                                 .toList();
    }


}
