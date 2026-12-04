package com.guilherme.scheduler.shared.valueObjects;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class MoneyConverter implements AttributeConverter<Money, Long> {
    @Override
    public Long convertToDatabaseColumn(Money money) {
        if(money == null) return null;
        return money.cents();
    }

    @Override
    public Money convertToEntityAttribute(Long money) {
        if(money == null) return null;
        return new Money(money);
    }
}
