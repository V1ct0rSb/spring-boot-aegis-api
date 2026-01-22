package com.github.v1ct0rsb.aegis.Cliente.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.github.v1ct0rsb.aegis.Cliente.dto.request.ClienteFiltroRequestDTO;
import com.github.v1ct0rsb.aegis.Cliente.dto.request.ClienteRegistroRequestDTO;
import com.github.v1ct0rsb.aegis.Cliente.dto.response.ClienteRegistroResponseDTO;
import com.github.v1ct0rsb.aegis.Cliente.dto.response.ClienteResponseDTO;
import com.github.v1ct0rsb.aegis.Cliente.service.ClienteService;
import com.github.v1ct0rsb.aegis.Incidente.dto.request.IncidenteRegistroRequestDTO;
import com.github.v1ct0rsb.aegis.Incidente.dto.response.IncidenteRegistroResponseDTO;
import com.github.v1ct0rsb.aegis.Incidente.dto.response.IncidenteResponseDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService service;

    //localhost:8080/clientes
    @Operation(summary = "registrarCliente", description = "Cadastrar os dados do cliente no banco de dados e possibilitando o login na conta")
    @ApiResponses({@ApiResponse(responseCode = "201", description = "Cliente cadastrado com sucesso no Banco de Dados"),
        @ApiResponse(responseCode = "409", description = "CPF do cliente informado ao registrar já foi cadastrado impossibilitando o registro do cliente")})
    @PostMapping
    public ResponseEntity<ClienteRegistroResponseDTO> registrarCliente(@Valid @RequestBody ClienteRegistroRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                             .body(service.registrarCliente(dto));
    }

    //localhost:8080/clientes
    @Operation(summary = "ListarClientesExample", description = "Listar os clientes cadastrados via ExampleMatcher")
    @ApiResponse(responseCode = "200", description = "Retorna com sucesso os dados solicitado do cliente conforme parametros")
    @GetMapping
    public ResponseEntity<Page<ClienteResponseDTO>> listarClientesExample(
        ClienteFiltroRequestDTO dto,
        Pageable pageable) {
        return ResponseEntity.ok()
                             .body(service.listarClientesExample(dto, pageable));
    }

    //localhost:8080/clientes/{id}/ativar
    @Operation(summary = "ativarCliente", description = "Ativar o login do cliente possibilitando o login no sistema")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Cliente ativado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Exibe uma mensagem de erro informando quer o Cliente não foi encontrado"),
        @ApiResponse(responseCode = "409", description = "Exibe uma mensagem de erro informando que o Cliente já está ATIVO")})
    @PatchMapping("/{id}/ativar")
    public ResponseEntity<ClienteResponseDTO> ativarCliente(@PathVariable UUID id) {
        return ResponseEntity.ok()
                             .body(service.ativarCliente(id));
    }

    //localhost:8080/clientes/{id}/desativar
    @Operation(summary = "desativarCliente", description = "Desativar o login do cliente impossibilitando o login no sistema")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Cliente desativado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Exibe uma mensagem de erro informando quer o Cliente não foi encontrado"),
        @ApiResponse(responseCode = "409", description = "Exibe uma mensagem de erro informando que o Cliente já está ATIVO")})
    @PatchMapping("/{id}/desativar")
    public ResponseEntity<ClienteResponseDTO> desativarCliente(@PathVariable UUID id) {
        return ResponseEntity.ok()
                             .body(service.desativarCliente(id));
    }

    //localhost:8080/clientes/{cpf}
    @Operation(summary = "deletarCliente", description = "Deletar o cliente do sistema")
    @ApiResponses({@ApiResponse(responseCode = "204", description = "Cliente deletado com sucesso"),
        @ApiResponse(responseCode = "409", description = "Exibe uma mensagem de erro informando que o CPF referente ao cliente solicitado não foi encontrado")})
    @DeleteMapping("/{cpf}")
    public ResponseEntity<Void> deletarUsuario(@PathVariable String cpf) {
        service.deletarUsuario(cpf);
        return ResponseEntity.noContent()
                             .build();
    }

    //localhost:8080/clientes/incidente
    @Operation(summary = "criarIncidente", description = "Registrar um incidente feito exclusivamente pelo cliente logador no sistema")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Registrar com sucesso o incidente feito pelo cliente"),
        @ApiResponse(responseCode = "404", description = "Exibe um erro informando que o CPF do cliente logado não foi encontrado ou está DESATIVADO")})
    @PostMapping("/incidente")
    public ResponseEntity<IncidenteRegistroResponseDTO> criarIncidente(
        @RequestBody IncidenteRegistroRequestDTO dto,
        Authentication authentication) {
        return ResponseEntity.status(HttpStatus.CREATED)
                             .body(service.criarIncidente(dto, authentication));
    }

    //localhost:8080/clientes/incidente
    @Operation(summary = "listarIncidente", description = "Listar os incidentes referentes ao cliente logado no sistema")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Retornar a lista com os detalhes do incidentes referentes ao respectivo cliente com sucesso"),
        @ApiResponse(responseCode = "404", description = "Exibe uma mensagem de erro informando que o CPF do cliente logado não foi encontrado no banco de dados ou encontra-se DESATIVADO")})
    @GetMapping("/incidente")
    public ResponseEntity<List<IncidenteResponseDTO>> listarIncidente(Authentication authentication) {
        return ResponseEntity.ok()
                             .body(service.listarIncidentes(authentication));
    }


}
