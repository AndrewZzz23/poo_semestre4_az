package com.example.demo.exceptions;

// Se lanza cuando se busca un registro por id y no existe. Responde 404.
public class NoEncontradoException extends RuntimeException {

    public NoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
