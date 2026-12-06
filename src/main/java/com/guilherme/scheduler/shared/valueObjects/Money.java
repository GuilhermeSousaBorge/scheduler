package com.guilherme.scheduler.shared.valueObjects;

import com.guilherme.scheduler.shared.exception.InvalidDataException;

import java.util.Objects;

public record Money(long cents) {

    public static final Money ZERO = new Money(0);

    public Money {
        if (cents < 0) throw new InvalidDataException("O valor não pode ser negativo");
    }

    public Money plus(Money other) {
        Objects.requireNonNull(other, "O valor somado não pode ser nulo");
        return new Money(Math.addExact(this.cents, other.cents));
    }
}
