package com.github.v1ct0rsb.aegis.Cliente.exception;

public class ClienteNaoEncontradoException extends RuntimeException {
    public ClienteNaoEncontradoException() {
        super("O cliente informado não foi encontrado!!");
    }
}