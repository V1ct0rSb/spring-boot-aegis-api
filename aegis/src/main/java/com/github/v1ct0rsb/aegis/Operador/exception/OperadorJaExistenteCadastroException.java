package com.github.v1ct0rsb.aegis.Operador.exception;

public class OperadorJaExistenteCadastroException extends RuntimeException {
    public OperadorJaExistenteCadastroException() {
        super("O email informado já existe no banco");
    }
}
