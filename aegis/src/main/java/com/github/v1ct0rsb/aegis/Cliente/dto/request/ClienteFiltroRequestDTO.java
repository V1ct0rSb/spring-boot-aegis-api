package com.github.v1ct0rsb.aegis.Cliente.dto.request;

import java.util.UUID;

public record ClienteFiltroRequestDTO(
    UUID id,
    String telefone,
    String cpf,
    String nome,
    Boolean ativo
) {
}
