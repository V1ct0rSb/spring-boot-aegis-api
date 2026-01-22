package com.github.v1ct0rsb.aegis.Incidente.dto.response;

import java.util.UUID;

public record IncidenteRegistroResponseDTO(
    UUID id,
    UUID cliente_id,
    UUID operador_id,
    String categoria,
    String cep,
    String endereco,
    String descricao
) {
}
