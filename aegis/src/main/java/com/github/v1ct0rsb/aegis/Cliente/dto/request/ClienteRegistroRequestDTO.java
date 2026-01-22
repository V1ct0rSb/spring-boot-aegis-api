package com.github.v1ct0rsb.aegis.Cliente.dto.request;

import java.time.LocalDate;

import org.hibernate.validator.constraints.br.CPF;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

public record ClienteRegistroRequestDTO(
    @NotNull(message = "O telefone é obrigatório")
    @Size(min = 10, max = 15, message = "Telefone inválido")
    String telefone,

    @CPF
    @NotBlank(message = "O cpf do usuário é obrigatório.")
    String cpf,

    @NotBlank(message = "O nome de usuário é obrigatório.")
    @Size(min = 3, max = 150, message = "O nome de usuário deve ter entre 3 e 150 caracteres.")
    String nome,

    @NotNull(message = "A data de nascimento é obrigatória.")
    @Past(message = "A data de nascimento deve ser no passado.")
    LocalDate dataNascimento,

    @NotBlank(message = "A senha do usuário é obrigatório.")
    @Size(min = 3, max = 20, message = "A senha do usuario deve ter entre 3 e 10 caracteres.")
    String senha
) {
}
