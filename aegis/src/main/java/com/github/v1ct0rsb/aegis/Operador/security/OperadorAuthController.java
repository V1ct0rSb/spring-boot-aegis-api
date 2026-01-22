package com.github.v1ct0rsb.aegis.Operador.security;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.github.v1ct0rsb.aegis.Cliente.security.JwtService;
import com.github.v1ct0rsb.aegis.Operador.dto.request.OperadorLoginRequestDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/operadores")

public class OperadorAuthController {
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    // Construtor MANUAL com @Qualifier
    public OperadorAuthController(
        JwtService jwtService,
        @Qualifier("operadorAuthenticationManager") AuthenticationManager authenticationManager
    ) {
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }


    @Operation(summary = "Login Operador", description = "Logar com EMAIL e SENHA")
    @ApiResponse(responseCode = "200", description = "Login realizado com sucesso")
    @PostMapping("/login")
    public String authenticate(@Valid @RequestBody OperadorLoginRequestDTO dto) {
        var authenticationToken = new UsernamePasswordAuthenticationToken(dto.email(), dto.senha());
        Authentication authenticated = authenticationManager.authenticate(authenticationToken);
        return jwtService.generateToken(authenticated);
    }
}
