package com.guilherme.scheduler.shared.valueObjects;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.time.Duration;

@Converter
public class DurationConverter implements AttributeConverter<Duration, Integer> {
    @Override
    public Integer convertToDatabaseColumn(Duration attribute) {
        if(attribute == null) return null;
        return Math.toIntExact(attribute.toMinutes());
    }

    @Override
    public Duration convertToEntityAttribute(Integer dbData) {
        if(dbData == null) return null;
        return Duration.ofMinutes(dbData);
    }
}
