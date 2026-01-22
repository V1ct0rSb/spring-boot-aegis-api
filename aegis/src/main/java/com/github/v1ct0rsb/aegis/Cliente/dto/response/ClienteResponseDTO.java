package com.github.v1ct0rsb.aegis.Cliente.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

//DTO da resposta das buscas/verificacoes de clientes
public record ClienteResponseDTO(
    UUID id,
    String cpf,
    String nome,
    String telefone,
    LocalDate dataNascimento,
    Boolean ativo,
    LocalDateTime criadoEm,
    LocalDateTime atualizadoEm
) {
}
