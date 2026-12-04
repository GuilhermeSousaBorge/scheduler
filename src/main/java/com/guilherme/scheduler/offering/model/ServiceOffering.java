package com.guilherme.scheduler.offering.model;

import com.guilherme.scheduler.shared.valueObjects.Money;
import com.guilherme.scheduler.shared.exception.InvalidDataException;
import com.guilherme.scheduler.shared.utils.TextNormalizer;
import com.guilherme.scheduler.vehicle.model.enums.VehicleCategory;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Duration;
import java.time.ZonedDateTime;
import java.util.*;

@Entity
@Table(name = "tb_service")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ServiceOffering {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50, nullable = false)
    private String name;

    @Column(name = "is_active", nullable = false)
    private boolean isActive;

    @Column(nullable = false)
    private String description;

    @OneToMany(mappedBy = "service", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CatalogItem> items = new ArrayList<>();

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private ZonedDateTime createdAt;
    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private ZonedDateTime updatedAt;

    public ServiceOffering(String name, String description, Map<VehicleCategory, CategoryPrice> categoryPrices) {
        this.name = TextNormalizer.normalize(name, "Nome", 50);
        this.description = TextNormalizer.normalize(description, "Descrição", 255);
        this.isActive = true;
        this.items = new ArrayList<>();
        if(categoryPrices == null) throw new InvalidDataException("informe o preço para todas as categorias");

        EnumSet<VehicleCategory> missingCategories = EnumSet.allOf(VehicleCategory.class);

        categoryPrices.entrySet().stream()
                .filter(cp -> Objects.nonNull(cp.getValue()))
                .map(Map.Entry::getKey)
                .forEach(missingCategories::remove
        );

        if(!missingCategories.isEmpty()){
            StringJoiner stringJoiner = new StringJoiner(", ");
            missingCategories.forEach(category -> stringJoiner.add(category.toString()));
            throw new InvalidDataException("Estão faltando preços para as categorias: " + stringJoiner);
        }

        categoryPrices.forEach((vehicleCategory, categoryPrice) -> {
            addItem(categoryPrice.price(), categoryPrice.duration(), vehicleCategory);
        });
    }

    public void deactivate() {
        this.isActive = false;
    }

    public void activate() {
        this.isActive = true;
    }

    public void rename(String name) {
        this.name = TextNormalizer.normalize(name, "Nome", 50);
    }

    public void changeDescription(String description) {
        this.description = TextNormalizer.normalize(description, "Descrição", 255);
    }

    public List<CatalogItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void changePrice(VehicleCategory category, Money priceInCents) {
        if(category == null) throw new InvalidDataException("Informe uma categoria valida");
        CatalogItem catalogItem = findItem(category);

        catalogItem.changePrice(priceInCents);
    }

    public void changeDuration(VehicleCategory category, Duration durationInMinutes) {
        if(category == null) throw new InvalidDataException("Informe uma categoria valida");
        CatalogItem catalogItem = findItem(category);
        catalogItem.changeDuration(durationInMinutes);
    }

    private void addItem(Money price, Duration duration, VehicleCategory category) {
        CatalogItem newItem = new CatalogItem(this, category, duration, price);
        this.items.add(newItem);
    }

    private CatalogItem findItem(VehicleCategory category){
        return  this.items.stream()
                .filter(i -> i.getCategory() ==  category)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Categoria nao encontrada: " + category + "para o serviço de id: " + this.id));
    }
}
