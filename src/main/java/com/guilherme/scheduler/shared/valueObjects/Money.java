package com.guilherme.scheduler.shared.valueObjects;

import com.guilherme.scheduler.shared.exception.InvalidDataException;

import java.util.Objects;

public record Money(long cents) {

    private static final long ZERO = 0;

    public Money {
        if(cents < 0){
            throw new InvalidDataException("preço precisa ser positivo");
        }
    }

    public Money plus(Money value){
        Objects.requireNonNull(value, "O valor não pode ser nulo");
        return new Money(Math.addExact(this.cents, value.cents));
    }

}
