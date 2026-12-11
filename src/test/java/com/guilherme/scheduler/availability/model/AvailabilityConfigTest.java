package com.guilherme.scheduler.availability.model;

import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalTime;
import java.time.ZoneId;

import static org.junit.jupiter.api.Assertions.assertThrows;

class AvailabilityConfigTest {

    private static final ZoneId ZONE = ZoneId.of("America/Sao_Paulo");

    @Test
    void rejectsZeroStepBecauseTheSlotLoopWouldNeverAdvance() {
        assertThrows(IllegalArgumentException.class,
                () -> new AvailabilityConfig(ZONE, LocalTime.of(8, 0), LocalTime.of(12, 0), Duration.ZERO));
    }

    @Test
    void rejectsOpeningAfterClosing() {
        assertThrows(IllegalArgumentException.class,
                () -> new AvailabilityConfig(ZONE, LocalTime.of(12, 0), LocalTime.of(8, 0), Duration.ofMinutes(30)));
    }
}
