package com.guilherme.scheduler.offering.model;

import com.guilherme.scheduler.shared.valueObjects.DurationConverter;
import com.guilherme.scheduler.shared.valueObjects.Money;
import com.guilherme.scheduler.shared.valueObjects.MoneyConverter;
import com.guilherme.scheduler.shared.exception.InvalidDataException;
import com.guilherme.scheduler.vehicle.model.enums.VehicleCategory;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Duration;
import java.time.ZonedDateTime;
import java.util.Objects;

@Entity
@Table(name = "tb_catalog")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class CatalogItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "service_id", nullable = false)
    private ServiceOffering service;

    @Column(nullable = false, columnDefinition = "vehicle_category")
    @Enumerated(EnumType.STRING)
    private VehicleCategory category;

    @Column(name = "duration_in_minutes", nullable = false)
    @Convert(converter = DurationConverter.class)
    private Duration durationInMinutes;

    @Column(name = "price_in_cents", nullable = false)
    @Convert(converter = MoneyConverter.class)
    private Money priceInCents;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private ZonedDateTime createdAt;
    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private ZonedDateTime updatedAt;

    public Duration getDuration() {
        return this.durationInMinutes;
    }

    void changeDuration(Duration durationInMinutes) {
        this.durationInMinutes = validateDurationInMinutes(durationInMinutes);
    }

    void changePrice(Money priceInCents) {
        this.priceInCents = validatePriceInCents(priceInCents);
    }

    CatalogItem(ServiceOffering service, VehicleCategory category, Duration durationInMinutes, Money priceInCents) {

        this.service = Objects.requireNonNull(service, "Serviço nao pode ser nulo/vazio");
        this.category = Objects.requireNonNull(category, "Categoria nao pode ser nulo/vazio");
        this.durationInMinutes = validateDurationInMinutes(durationInMinutes);
        this.priceInCents = validatePriceInCents(priceInCents);
    }

    private Duration validateDurationInMinutes(Duration durationInMinutes) {
        if(durationInMinutes.isNegative() || durationInMinutes.isZero()) throw new InvalidDataException("duração precisa ser positivo");
        return durationInMinutes;
    }

    private Money validatePriceInCents(Money priceInCents) {
        if(priceInCents.cents() < 0) throw new InvalidDataException("preço precisa ser positivo");
        return priceInCents;
    }
}
