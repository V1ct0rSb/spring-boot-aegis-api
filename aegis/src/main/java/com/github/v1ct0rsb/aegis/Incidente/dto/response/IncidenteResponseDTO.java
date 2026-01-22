package com.github.v1ct0rsb.aegis.Incidente.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

import com.github.v1ct0rsb.aegis.Incidente.entity.enums.CategoriaEnum;
import com.github.v1ct0rsb.aegis.Operador.entity.enums.StatusEnum;

public record IncidenteResponseDTO(
    UUID id,
    StatusEnum status,
    CategoriaEnum categoria,
    String cep,
    String endereco,
    LocalDateTime criadoEm,
    LocalDateTime atualizadoEm
) {
}
