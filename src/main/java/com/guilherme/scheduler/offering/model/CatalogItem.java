package com.guilherme.scheduler.offering.model;

import com.guilherme.scheduler.shared.exception.InvalidDataException;
import com.guilherme.scheduler.shared.valueObjects.DurationConverter;
import com.guilherme.scheduler.shared.valueObjects.Money;
import com.guilherme.scheduler.shared.valueObjects.MoneyConverter;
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
    private Duration duration;

    @Column(name = "price_in_cents", nullable = false)
    @Convert(converter = MoneyConverter.class)
    private Money price;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private ZonedDateTime createdAt;
    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private ZonedDateTime updatedAt;

    CatalogItem(ServiceOffering service, VehicleCategory category, Duration duration, Money price) {
        this.service = Objects.requireNonNull(service, "O serviço não pode ser nulo");
        this.category = Objects.requireNonNull(category, "A categoria não pode ser nula");
        this.duration = validateDuration(duration);
        this.price = validatePrice(price);
    }

    void changeDuration(Duration duration) {
        this.duration = validateDuration(duration);
    }

    void changePrice(Money price) {
        this.price = validatePrice(price);
    }

    private static Duration validateDuration(Duration duration) {
        if (duration == null) throw new InvalidDataException("Informe a duração");
        if (duration.isNegative() || duration.isZero()) throw new InvalidDataException("A duração precisa ser positiva");
        if (duration.toSecondsPart() != 0 || duration.toNanosPart() != 0) {
            throw new InvalidDataException("A duração precisa ser em minutos inteiros");
        }
        return duration;
    }

    private static Money validatePrice(Money price) {
        if (price == null) throw new InvalidDataException("Informe o preço");
        if (price.cents() == 0) throw new InvalidDataException("O preço precisa ser maior que zero");
        return price;
    }
}
