package com.guilherme.scheduler.vehicle.model.valueObjects;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class PlateConverter implements AttributeConverter<Plate, String> {
    @Override
    public String convertToDatabaseColumn(Plate attribute) {
        if (attribute == null) return null;
        return attribute.value();
    }

    @Override
    public Plate convertToEntityAttribute(String dbData) {
        if (dbData == null) return null;
        return new Plate(dbData);
    }
}
