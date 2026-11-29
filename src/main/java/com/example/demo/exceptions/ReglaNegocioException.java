package com.example.demo.exceptions;

// Se lanza cuando los datos no cumplen una regla del negocio
// (documento repetido, longitud invalida, etc.). Responde 400.
public class ReglaNegocioException extends RuntimeException {

    public ReglaNegocioException(String mensaje) {
        super(mensaje);
    }
}
