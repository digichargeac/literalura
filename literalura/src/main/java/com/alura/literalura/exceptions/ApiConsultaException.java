package com.alura.literalura.exceptions;

public class ApiConsultaException extends RuntimeException {

    public ApiConsultaException(String mensagem) {
        super(mensagem);
    }

    public ApiConsultaException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}