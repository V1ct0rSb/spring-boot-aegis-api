package com.github.v1ct0rsb.aegis.Cliente.security;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.github.v1ct0rsb.aegis.Cliente.dto.request.ClienteLoginRequestDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/clientes")
public class AuthenticatedController {
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthenticatedController(
        JwtService jwtService,
        @Qualifier("clienteAuthenticationManager") AuthenticationManager authenticationManager
    ) {
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    @Operation(summary = "Login", description = "Logar com CPF e SENHA para entrar no sistema e retorna um TOKEN")
    @ApiResponse(responseCode = "200", description = "Login realizado com sucesso e TOKEN disponibilizado com sucesso")
    @PostMapping("/login")
    public String authenticate(@Valid @RequestBody ClienteLoginRequestDTO dto) {

        var authenticationToken = new UsernamePasswordAuthenticationToken(dto.cpf(), dto.senha());

        Authentication authenticated = authenticationManager.authenticate(authenticationToken);

        return jwtService.generateToken(authenticated);
    }
}
