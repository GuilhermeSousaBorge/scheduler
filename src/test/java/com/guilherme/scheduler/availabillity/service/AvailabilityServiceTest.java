package com.guilherme.scheduler.availabillity.service;

import com.guilherme.scheduler.availability.model.AppointmentStatus;
import com.guilherme.scheduler.availability.model.Appointment;
import com.guilherme.scheduler.availability.model.AvailabilityConfig;
import com.guilherme.scheduler.availability.model.AvailableSlot;
import com.guilherme.scheduler.availability.service.AvailabilityService;
import org.junit.jupiter.api.Test;

import java.time.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AvailabilityServiceTest {

    private static final ZoneId FUSO = ZoneId.of("America/Sao_Paulo");
    private static final LocalDate QUARTA = LocalDate.of(2026, 10, 28);
    private static final LocalDate QUINTA = LocalDate.of(2026, 10, 29);

    private final AvailabilityService service = new AvailabilityService();

    @Test
    void boxSemAgendamentosOfereceTodosOsHorariosQueCabemNoExpediente() {
        // Arrange
        var config = new AvailabilityConfig(FUSO, LocalTime.of(8, 0), LocalTime.of(10, 0), Duration.ofMinutes(30));
        List<Appointment> appointments = List.of();
        List<Long> boxIds = List.of(1L);

        // Act
        var resultado = service.findSlots(
                QUARTA, Duration.ofHours(1), appointments, boxIds, config);

        // Assert
        var esperado = List.of(
                new AvailableSlot(1L, em(8, 0, QUARTA)),
                new AvailableSlot(1L, em(8, 30, QUARTA)),
                new AvailableSlot(1L, em(9, 0, QUARTA))
        );
        assertEquals(esperado, resultado);
    }

    @Test
    void boxComAgendamentosCanceladosEmAndamento(){
        //Arrange
        var config = new AvailabilityConfig(FUSO, LocalTime.of(8, 0), LocalTime.of(12, 0), Duration.ofMinutes(30));
        List<Appointment> appointments = List.of(
                new Appointment(1L, em(9, 0, QUINTA), em(10, 0, QUINTA), AppointmentStatus.SCHEDULED),
                new Appointment(1L, em(10, 30, QUINTA), em(11, 30, QUINTA), AppointmentStatus.IN_USE),

                new Appointment(2L, em(8, 0, QUINTA), em(9, 0, QUINTA), AppointmentStatus.IN_USE),
                new Appointment(2L, em(9, 0, QUINTA), em(10, 0, QUINTA), AppointmentStatus.SCHEDULED)

        );
        List<Long> boxIds = List.of(1L, 2L, 3L);

        //Act
        var resultado = service.findSlots(
                QUINTA, Duration.ofHours(1), appointments, boxIds, config
        );
        //Assert
        var esperado = List.of(
                new AvailableSlot(1L, em(8, 0, QUINTA)),
                new AvailableSlot(2L, em(10, 0, QUINTA)),
                new AvailableSlot(2L, em(10, 30, QUINTA)),
                new AvailableSlot(2L, em(11, 0, QUINTA)),
                new AvailableSlot(3L, em(8, 0, QUINTA)),
                new AvailableSlot(3L, em(8, 30, QUINTA)),
                new AvailableSlot(3L, em(9, 0, QUINTA)),
                new AvailableSlot(3L, em(9, 30, QUINTA)),
                new AvailableSlot(3L, em(10, 0, QUINTA)),
                new AvailableSlot(3L, em(10, 30, QUINTA)),
                new AvailableSlot(3L, em(11, 0, QUINTA))
        );
        assertEquals(esperado, resultado);
    }

    /**
     * @param hora
     * @param minuto
     * @return
     */
    private ZonedDateTime em(int hora, int minuto, LocalDate data) {
        return ZonedDateTime.of(data, LocalTime.of(hora, minuto), FUSO);
    }
}
