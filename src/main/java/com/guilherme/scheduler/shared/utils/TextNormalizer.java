package com.guilherme.scheduler.shared.utils;

import com.guilherme.scheduler.shared.exception.InvalidDataException;

public class TextNormalizer {


    public TextNormalizer() {}

    public static String normalize(String value, String field, Integer maxLength) {
        if(value == null || value.isBlank()) throw new InvalidDataException(field + " não pode ser vazio");

        if(maxLength != null && value.length() > maxLength) throw new InvalidDataException(field + " não pode passar de " + maxLength + " caracteres");
        return value.toUpperCase().trim();
    }

}
