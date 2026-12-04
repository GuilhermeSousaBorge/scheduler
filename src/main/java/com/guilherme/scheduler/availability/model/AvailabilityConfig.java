package com.guilherme.scheduler.availability.model;

import java.time.Duration;
import java.time.LocalTime;
import java.time.ZoneId;

public record AvailabilityConfig(ZoneId zone, LocalTime opening, LocalTime closing, Duration step){}
