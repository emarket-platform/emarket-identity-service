package com.gmail.alexei28.emarket.identity.service.entity;
/*
   LOCKED и DISABLED — разные состояния.
   Например, временная блокировка после неудачных попыток входа не должна означать административное отключение аккаунта.
*/
public enum AccountStatus {
    PENDING_VERIFICATION, // Email ещё не подтверждён
    ACTIVE, // Аккаунт активен
    LOCKED, // Аккаунт временно заблокирован
    DISABLED, // Аккаунт отключён администратором или системой
    DELETED // Аккаунт удалён логически
}