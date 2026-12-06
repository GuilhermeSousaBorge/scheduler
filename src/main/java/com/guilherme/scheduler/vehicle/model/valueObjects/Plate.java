package com.guilherme.scheduler.vehicle.model.valueObjects;

import com.guilherme.scheduler.shared.exception.InvalidDataException;

public record Plate(String value) {

    private static final String FORMAT = "^[A-Z]{3}[0-9][A-Z0-9][0-9]{2}$";

    public Plate {
        if (value == null) throw new InvalidDataException("Placa não pode ser vazia");

        value = value.replaceAll("[\\s-]", "").toUpperCase();

        if (!value.matches(FORMAT)) throw new InvalidDataException("Placa inválida");
    }
}
