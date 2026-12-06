package com.guilherme.scheduler.availability.service;

import com.guilherme.scheduler.availability.model.Occupation;
import com.guilherme.scheduler.availability.model.AppointmentStatus;
import com.guilherme.scheduler.availability.model.AvailabilityConfig;
import com.guilherme.scheduler.availability.model.AvailableSlot;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

public class AvailabilityService {

    public List<AvailableSlot> findSlots(
            LocalDate day, Duration serviceDuration, List<Occupation> occupations, List<Long> boxIds,
            AvailabilityConfig config) {

        LocalTime opening = config.opening();
        LocalTime closing = config.closing();

        Duration step = config.step();

        var blocking = List.of(AppointmentStatus.SCHEDULED, AppointmentStatus.IN_USE);

        List<AvailableSlot> availableSlots = new ArrayList<>();
        ZonedDateTime closingTime = ZonedDateTime.of(day, closing, config.zone());
        for (var box : boxIds) {
            List<Occupation> boxOccupations = occupations.stream().filter(occupation -> occupation.boxId().equals(box)
                    && occupation.start().withZoneSameInstant(config.zone()).toLocalDate().isEqual(day) && blocking.contains(occupation.status())).toList();

            ZonedDateTime t = ZonedDateTime.of(day, opening, config.zone());

            while (!t.plus(serviceDuration).isAfter(closingTime)){
                boolean conflicts = false;
                ZonedDateTime candidateEnd = t.plus(serviceDuration);
                for (var occupation : boxOccupations) {

                    if(occupation.end().isAfter(t) && candidateEnd.isAfter(occupation.start())){
                        conflicts = true;
                        break;
                    }
                }
                if(!conflicts){
                    availableSlots.add(new AvailableSlot(box, t));
                }
                t = t.plus(step);
            }

        }

        return availableSlots;
    }
}
