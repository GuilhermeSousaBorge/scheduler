package com.guilherme.scheduler.vehicle.model;

import com.guilherme.scheduler.shared.exception.InvalidDataException;
import com.guilherme.scheduler.shared.utils.TextNormalizer;
import com.guilherme.scheduler.vehicle.model.enums.VehicleCategory;
import com.guilherme.scheduler.vehicle.model.valueObjects.Plate;
import com.guilherme.scheduler.vehicle.model.valueObjects.PlateConverter;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.ZonedDateTime;
import java.util.Objects;

@Entity
@Table(name = "tb_vehicle")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "owner_id", nullable = false)
    private Long ownerId;

    @Column(nullable = false, length = 50)
    private String brand;

    @Column(nullable = false, length = 150)
    private String model;

    @Column(nullable = false, columnDefinition = "vehicle_category")
    @Enumerated(EnumType.STRING)
    private VehicleCategory category;

    @Column(nullable = false, length = 7)
    @Convert(converter = PlateConverter.class)
    private Plate plate;

    @Column(name = "is_active", nullable = false)
    private boolean isActive;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private ZonedDateTime createdAt;
    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private ZonedDateTime updatedAt;

    public Vehicle(Long ownerId, String brand, String model, VehicleCategory category, Plate plate) {
        this.ownerId = Objects.requireNonNull(ownerId, "O dono do veículo não pode ser nulo");
        this.brand = TextNormalizer.normalize(brand, "Marca", 50);
        this.model = TextNormalizer.normalize(model, "Modelo", 150);
        if (category == null) throw new InvalidDataException("Informe a categoria do veículo");
        this.category = category;
        this.plate = Objects.requireNonNull(plate, "A placa não pode ser nula");
        this.isActive = true;
    }

    public boolean isOwnedBy(Long userId) {
        return Objects.equals(this.ownerId, userId);
    }

    public void deactivate() {
        this.isActive = false;
    }
}
