package com.github.v1ct0rsb.aegis.Operador.dto.response;

import com.github.v1ct0rsb.aegis.Operador.entity.enums.TipoOperadorEnum;

public record OperadorResgistroResponseDTO(
    String nome,
    TipoOperadorEnum tipoOperador,
    String email
) {
}
