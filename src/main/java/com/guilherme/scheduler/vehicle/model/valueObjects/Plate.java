package com.guilherme.scheduler.vehicle.model.valueObjects;

import com.guilherme.scheduler.shared.exception.InvalidDataException;


public record Plate(String value) {

    public Plate {

        if(value == null) throw new InvalidDataException("Placa não pode ser vazia");

        value = value.replaceAll("[\\s-]", "").toUpperCase();

        if(!validate(value)) {
            throw new InvalidDataException("Placa invalida");
        }
    }

    private boolean validate(String rawPlate) {
        return rawPlate.matches("^[A-Z]{3}[0-9][A-Z0-9][0-9]{2}$");
    }
}
