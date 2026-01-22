package com.github.v1ct0rsb.aegis.Operador.dto.request;

import com.github.v1ct0rsb.aegis.Operador.entity.enums.TipoOperadorEnum;

public record OperadorRegistroResquestDTO(
    String email,
    String nome,
    String senha,
    TipoOperadorEnum tipoOperador
) {
}
