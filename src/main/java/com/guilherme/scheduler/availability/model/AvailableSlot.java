package com.guilherme.scheduler.availability.model;

import java.time.ZonedDateTime;

public record AvailableSlot(Long boxId, ZonedDateTime start){}
