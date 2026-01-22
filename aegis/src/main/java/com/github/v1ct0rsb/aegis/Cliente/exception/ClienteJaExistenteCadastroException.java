package com.github.v1ct0rsb.aegis.Cliente.exception;

public class ClienteJaExistenteCadastroException extends RuntimeException {
    public ClienteJaExistenteCadastroException() {
        super("O CPF informado já foi cadastrado no nosso banco de dados!!");
    }
}
