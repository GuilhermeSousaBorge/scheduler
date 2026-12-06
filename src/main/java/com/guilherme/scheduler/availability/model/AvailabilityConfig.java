package com.guilherme.scheduler.availability.model;

import java.time.Duration;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Objects;

public record AvailabilityConfig(ZoneId zone, LocalTime opening, LocalTime closing, Duration step) {

    public AvailabilityConfig {
        Objects.requireNonNull(zone, "O fuso não pode ser nulo");
        Objects.requireNonNull(opening, "A abertura não pode ser nula");
        Objects.requireNonNull(closing, "O fechamento não pode ser nulo");
        Objects.requireNonNull(step, "O passo não pode ser nulo");
        if (!opening.isBefore(closing)) {
            throw new IllegalArgumentException("A abertura precisa ser antes do fechamento");
        }
        if (step.isNegative() || step.isZero()) {
            throw new IllegalArgumentException("O passo precisa ser positivo");
        }
    }
}
