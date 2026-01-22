package com.github.v1ct0rsb.aegis.Cliente.exception;

public class ClienteJaInativoException extends RuntimeException {
    public ClienteJaInativoException() {
        super("O cliente já está inativo e não pode ser desativado novamente.");
    }
}