package com.teteu.libraryapi.exceptions;

public class RegistroDuplicado extends RuntimeException{
    public RegistroDuplicado(String msg) {
        super(msg);
    }
}
