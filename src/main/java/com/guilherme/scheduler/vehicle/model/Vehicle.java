package com.guilherme.scheduler.vehicle.model;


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

@Entity
@Table(name = "tb_vehicle")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String model;

    @Column(nullable = false, length = 50)
    private String brand;

    @Column(nullable = false, columnDefinition = "vehicle_category")
    @Enumerated(EnumType.STRING)
    private VehicleCategory category;

    @Column(nullable = false, length = 7)
    @Convert(converter = PlateConverter.class)
    private Plate plate;

    @Column(nullable = false, name = "is_active")
    private boolean isActive;

    @Column(nullable = false, name = "owner_id")
    private long ownerId;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private ZonedDateTime createdAt;
    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private ZonedDateTime updatedAt;

    public Vehicle(String model, String brand, VehicleCategory category, Plate plate, long ownerId) {

        this.model = TextNormalizer.normalize(model, "Modelo", 150);
        this.brand = TextNormalizer.normalize(brand, "Marca", 50);
        this.category = category;
        this.plate = plate;
        this.isActive = true;
        this.ownerId = ownerId;
    }

    public void deactivate() {
        this.isActive = false;
    }
}
