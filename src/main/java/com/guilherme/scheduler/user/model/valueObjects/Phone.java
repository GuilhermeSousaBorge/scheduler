package com.guilherme.scheduler.user.model.valueObjects;

import com.guilherme.scheduler.shared.exception.InvalidDataException;

public record Phone(String number) {

    public Phone {
        if (!validate(number)) {
            throw new InvalidDataException("Telefone inválido. Use o formato +5534999999999");
        }
    }

    private boolean validate(String number) {
        return number != null && number.matches("^\\+\\d{13}$");
    }
}
