package com.github.v1ct0rsb.aegis.Operador.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.github.v1ct0rsb.aegis.Cliente.dto.response.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionOperadorHandler {


    //404 -> Nao encontrado
    @ExceptionHandler(OperadorNaoEncontradoException.class)
    public ResponseEntity<ErrorResponse> handleOperadorNaoEncontrado(OperadorNaoEncontradoException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                             .body(new ErrorResponse(ex.getMessage()));
    }

    //409 -> Conflito
    @ExceptionHandler(OperadorJaExistenteCadastroException.class)
    public ResponseEntity<ErrorResponse> handleOperadorJaExistenteCadastro(OperadorJaExistenteCadastroException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                             .body(new ErrorResponse(ex.getMessage()));
    }
}