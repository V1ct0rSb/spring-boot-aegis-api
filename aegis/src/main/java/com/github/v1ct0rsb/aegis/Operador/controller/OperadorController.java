package com.github.v1ct0rsb.aegis.Operador.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.github.v1ct0rsb.aegis.Incidente.dto.response.IncidenteResponseDTO;
import com.github.v1ct0rsb.aegis.Operador.dto.request.OperadorRegistroResquestDTO;
import com.github.v1ct0rsb.aegis.Operador.dto.response.OperadorResgistroResponseDTO;
import com.github.v1ct0rsb.aegis.Operador.service.OperadorService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/operadores")
@RequiredArgsConstructor
public class OperadorController {

    private final OperadorService service;

    //localhost:8080/operador
    @Operation(summary = "registrarCliente", description = "Cadastrar os dados do operador no banco de dados e possibilitando o login na conta")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Operador cadastrado com sucesso no Banco de Dados"),
        @ApiResponse(responseCode = "409", description = "EMAIL do operador informado ao registrar já foi cadastrado impossibilitando o registro do operador")})
    @PostMapping
    public ResponseEntity<OperadorResgistroResponseDTO> registrarOperador(@RequestBody OperadorRegistroResquestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                             .body(service.registrarOperador(dto));
    }

    //localhost:8080/operador/incidente
    @Operation(summary = "listarIncidentes", description = "Listar os incidentes referentes ao operador logado no sistema")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Retornar com sucesso a lista com os detalhes do incidentes referentes ao respectivo operador"),
        @ApiResponse(responseCode = "404", description = "Exibe uma mensagem de erro informando que o EMAIL do operador logado não foi encontrado no banco de dados")})
    @GetMapping("/incidente")
    public ResponseEntity<List<IncidenteResponseDTO>> listarIncidentes(Authentication authentication) {
        return ResponseEntity.ok()
                             .body(service.listarIncidentes(authentication));
    }
}
