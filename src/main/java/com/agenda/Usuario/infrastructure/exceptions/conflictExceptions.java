package com.agenda.Usuario.infrastructure.exceptions;

public class conflictExceptions extends RuntimeException{

    public conflictExceptions(String mensagem){
        super(mensagem);
    }

    public conflictExceptions(String mensagem, Throwable throwable){
        super (mensagem);
    }
}
