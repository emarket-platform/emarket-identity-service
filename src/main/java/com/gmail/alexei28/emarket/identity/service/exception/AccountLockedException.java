package com.gmail.alexei28.emarket.identity.service.exception;

public class AccountLockedException extends RuntimeException {

    public AccountLockedException() {
        super("Account is locked");
    }
}