package com.guilherme.scheduler.shared.utils;

import com.guilherme.scheduler.shared.exception.InvalidDataException;

public final class TextNormalizer {


    private TextNormalizer() {}

    public static String normalize(String value, String field, Integer maxLength) {
        if(value == null || value.isBlank()) throw new InvalidDataException(field + " não pode ser vazio");

        value = value.trim();
        if(maxLength != null && value.length() > maxLength) throw new InvalidDataException(field + " não pode passar de " + maxLength + " caracteres");
        return value;
    }

}
