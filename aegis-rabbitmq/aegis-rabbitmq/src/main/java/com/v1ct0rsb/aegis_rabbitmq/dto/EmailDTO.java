package com.v1ct0rsb.aegis_rabbitmq.dto;

import java.util.UUID;

public record EmailDTO(
    UUID id,
    String email,
    String titulo,
    String texto
) {
}