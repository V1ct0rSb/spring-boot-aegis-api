package com.github.v1ct0rsb.aegis.Cliente.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.github.v1ct0rsb.aegis.Cliente.dto.response.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    //409
    @ExceptionHandler(ClienteJaAtivoException.class)
    public ResponseEntity<ErrorResponse> handleClienteJaAtivo(ClienteJaAtivoException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                             .body(new ErrorResponse(ex.getMessage()));
    }

    //409
    @ExceptionHandler(ClienteJaInativoException.class)
    public ResponseEntity<ErrorResponse> handleClienteJaInativo(ClienteJaInativoException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                             .body(new ErrorResponse(ex.getMessage()));
    }

    //404
    @ExceptionHandler(ClienteNaoEncontradoException.class)
    public ResponseEntity<ErrorResponse> handleClienteNaoEncontrado(ClienteNaoEncontradoException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                             .body(new ErrorResponse(ex.getMessage()));
    }

    //409
    @ExceptionHandler(ClienteJaExistenteCadastroException.class)
    public ResponseEntity<ErrorResponse> handleClienteJaExistenteCadastro(ClienteJaExistenteCadastroException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                             .body(new ErrorResponse(ex.getMessage()));
    }
}