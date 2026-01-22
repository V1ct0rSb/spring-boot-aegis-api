package com.github.v1ct0rsb.aegis.Operador.entity;

import java.util.UUID;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmailRabbitModel {
    private UUID id;
    private String email;
    private String titulo;
    private String texto;
}
