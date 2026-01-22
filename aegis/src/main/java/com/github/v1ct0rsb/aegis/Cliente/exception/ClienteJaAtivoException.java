package com.github.v1ct0rsb.aegis.Cliente.exception;

public class ClienteJaAtivoException extends RuntimeException {
    public ClienteJaAtivoException() {
        super("O cliente já está ativo e não pode ser ativado novamente.");
    }
}