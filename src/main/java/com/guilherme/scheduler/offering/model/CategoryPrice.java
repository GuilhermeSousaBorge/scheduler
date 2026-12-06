package com.guilherme.scheduler.offering.model;

import com.guilherme.scheduler.shared.valueObjects.Money;

import java.time.Duration;

public record CategoryPrice(
        Money price,
        Duration duration
) {
}
