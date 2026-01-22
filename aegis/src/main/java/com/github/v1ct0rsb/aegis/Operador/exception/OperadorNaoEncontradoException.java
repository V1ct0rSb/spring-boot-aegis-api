package com.github.v1ct0rsb.aegis.Operador.exception;

public class OperadorNaoEncontradoException extends RuntimeException {
    public OperadorNaoEncontradoException() {
        super("O operador informado não foi encontrado!!");
    }
}