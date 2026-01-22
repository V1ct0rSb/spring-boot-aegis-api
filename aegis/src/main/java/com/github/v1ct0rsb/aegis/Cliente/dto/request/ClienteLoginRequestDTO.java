package com.github.v1ct0rsb.aegis.Cliente.dto.request;

import org.hibernate.validator.constraints.br.CPF;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;


public record ClienteLoginRequestDTO(
    @CPF
    @NotEmpty(message = "O cpf do usuário é obrigatório.")
    String cpf,

    @NotEmpty(message = "A senha do usuário é obrigatório.")
    @Size(min = 3, max = 20, message = "A senha do usuario deve ter entre 3 e 10 caracteres.")
    String senha
) {
}
