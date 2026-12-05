package com.gmail.alexei28.emarket.identity.service.exception;

public class EmailAlreadyRegisteredException extends RuntimeException {

    public EmailAlreadyRegisteredException() {
        super("An account with this email address already exists.");
    }
}