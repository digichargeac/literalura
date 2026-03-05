package com.alura.literalura.exceptions;

public class ConversaoJsonException extends RuntimeException {

    public ConversaoJsonException(String mensagem) {
        super(mensagem);
    }

    public ConversaoJsonException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}