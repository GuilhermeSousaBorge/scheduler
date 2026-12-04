package com.guilherme.scheduler.availability.model;

import java.time.ZonedDateTime;

public record Appointment(Long boxId, ZonedDateTime start, ZonedDateTime end, AppointmentStatus status){}
