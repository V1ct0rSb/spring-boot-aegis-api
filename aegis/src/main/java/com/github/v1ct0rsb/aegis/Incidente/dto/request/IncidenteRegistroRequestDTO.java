package com.github.v1ct0rsb.aegis.Incidente.dto.request;

import com.github.v1ct0rsb.aegis.Incidente.entity.enums.CategoriaEnum;

public record IncidenteRegistroRequestDTO(
    CategoriaEnum categoria,
    String cep,
    String descricao,
    String endereco
) {
}
