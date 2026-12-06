package com.guilherme.scheduler.offering.model;

import com.guilherme.scheduler.shared.valueObjects.Money;
import com.guilherme.scheduler.shared.exception.InvalidDataException;
import com.guilherme.scheduler.vehicle.model.enums.VehicleCategory;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.EnumMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ServiceOfferingTest {

    private static final String NAME = "Lavagem";
    private static final String DESCRIPTION = "Lavagem completa";

    private Map<VehicleCategory, CategoryPrice> fullPrices() {
        Map<VehicleCategory, CategoryPrice> prices = new EnumMap<>(VehicleCategory.class);
        for (VehicleCategory category : VehicleCategory.values()) {
            int step = category.ordinal() + 1;
            prices.put(category, new CategoryPrice(new Money(1000L * step), Duration.ofMinutes(15 * step)));
        }
        return prices;
    }

    private CatalogItem itemOf(ServiceOffering service, VehicleCategory category) {
        return service.getItems().stream()
                .filter(i -> i.getCategory() == category)
                .findFirst()
                .orElseGet(() -> fail("falta item para " + category));
    }

    @Test
    void createsOneItemPerCategoryPointingBackToTheService() {
        // Arrange
        // fullPrices() usa valores diferentes por categoria, e preço != duração:
        // assim o teste pega troca de campos e troca de categoria
        Map<VehicleCategory, CategoryPrice> prices = fullPrices();

        // Act
        ServiceOffering service = new ServiceOffering(NAME, DESCRIPTION, prices);

        // Assert
        assertEquals(VehicleCategory.values().length, service.getItems().size());
        for (VehicleCategory category : VehicleCategory.values()) {
            CatalogItem item = itemOf(service, category);
            CategoryPrice expected = prices.get(category);
            assertEquals(expected.price(), item.getPrice(), "preço de " + category);
            assertEquals(expected.duration(), item.getDuration(), "duração de " + category);
        }
        service.getItems().forEach(item -> assertSame(service, item.getService()));
    }

    @Test
    void rejectsPricesMissingCategoriesAndNamesBothInTheMessage() {
        // Arrange
        Map<VehicleCategory, CategoryPrice> prices = fullPrices();
        prices.remove(VehicleCategory.SUV);
        prices.remove(VehicleCategory.PICKUP_LARGE);

        // Act
        InvalidDataException ex = assertThrows(InvalidDataException.class,
                () -> new ServiceOffering(NAME, DESCRIPTION, prices));

        // Assert
        assertTrue(ex.getMessage().contains("SUV"));
        assertTrue(ex.getMessage().contains("PICKUP_LARGE"));
    }

    @Test
    void rejectsEmptyPricesAndNamesAllCategoriesInTheMessage() {
        // Arrange
        Map<VehicleCategory, CategoryPrice> prices = new EnumMap<>(VehicleCategory.class);

        // Act
        InvalidDataException ex = assertThrows(InvalidDataException.class,
                () -> new ServiceOffering(NAME, DESCRIPTION, prices));

        // Assert
        for (VehicleCategory category : VehicleCategory.values()) {
            assertTrue(ex.getMessage().contains(category.name()), "mensagem não cita " + category);
        }
    }

    @Test
    void rejectsNullPrices() {
        // Act + Assert
        assertThrows(InvalidDataException.class,
                () -> new ServiceOffering(NAME, DESCRIPTION, null));
    }

    @Test
    void rejectsNullPriceForACategory() {
        // Arrange
        Map<VehicleCategory, CategoryPrice> prices = fullPrices();
        prices.put(VehicleCategory.SEDAN, null);

        // Act + Assert
        assertThrows(InvalidDataException.class,
                () -> new ServiceOffering(NAME, DESCRIPTION, prices));
    }

    @Test
    void newServiceIsActive() {
        // Act
        ServiceOffering service = new ServiceOffering(NAME, DESCRIPTION, fullPrices());

        // Assert
        assertTrue(service.isActive());
    }

    @Test
    void exposedItemsListIsReadOnly() {
        // Arrange
        ServiceOffering service = new ServiceOffering(NAME, DESCRIPTION, fullPrices());
        CatalogItem existing = service.getItems().get(0);

        // Act + Assert
        assertThrows(UnsupportedOperationException.class,
                () -> service.getItems().add(existing));
    }

    @Test
    void changingThePriceOfOneCategoryLeavesTheOtherItemsUntouched() {
        // Arrange
        Map<VehicleCategory, CategoryPrice> prices = fullPrices();
        ServiceOffering service = new ServiceOffering(NAME, DESCRIPTION, prices);
        VehicleCategory changed = VehicleCategory.SUV;
        Money newPrice = new Money(99_999);

        // Act
        service.changePrice(changed, newPrice);

        // Assert
        assertEquals(newPrice, itemOf(service, changed).getPrice());
        assertEquals(prices.get(changed).duration(), itemOf(service, changed).getDuration());
        for (VehicleCategory category : VehicleCategory.values()) {
            if (category == changed) continue;
            assertEquals(prices.get(category).price(), itemOf(service, category).getPrice(),
                    "preço de " + category + " não deveria mudar");
            assertEquals(prices.get(category).duration(), itemOf(service, category).getDuration(),
                    "duração de " + category + " não deveria mudar");
        }
    }

    @Test
    void rejectsNullCategoryWhenChangingPriceOrDuration() {
        // Arrange
        ServiceOffering service = new ServiceOffering(NAME, DESCRIPTION, fullPrices());

        // Act + Assert
        assertThrows(InvalidDataException.class, () -> service.changePrice(null, new Money(5000)));
        assertThrows(InvalidDataException.class, () -> service.changeDuration(null, Duration.ofMinutes(30)));
    }

    @Test
    void trimsTheName() {
        // Act
        ServiceOffering service = new ServiceOffering(" Lavagem ", DESCRIPTION, fullPrices());

        // Assert
        assertEquals("Lavagem", service.getName());
    }

    @Test
    void rejectsZeroPrice() {
        // Arrange
        Map<VehicleCategory, CategoryPrice> prices = fullPrices();
        prices.put(VehicleCategory.SUV, new CategoryPrice(Money.ZERO, Duration.ofMinutes(30)));

        // Act + Assert
        assertThrows(InvalidDataException.class,
                () -> new ServiceOffering(NAME, DESCRIPTION, prices));
    }

    @Test
    void rejectsDurationWithLeftoverSeconds() {
        // Arrange
        ServiceOffering service = new ServiceOffering(NAME, DESCRIPTION, fullPrices());

        // Act + Assert
        assertThrows(InvalidDataException.class,
                () -> service.changeDuration(VehicleCategory.SUV, Duration.ofSeconds(90)));
    }

    @Test
    void rejectsNullPriceOrDurationWhenChanging() {
        // Arrange
        ServiceOffering service = new ServiceOffering(NAME, DESCRIPTION, fullPrices());

        // Act + Assert
        assertThrows(InvalidDataException.class, () -> service.changePrice(VehicleCategory.SUV, null));
        assertThrows(InvalidDataException.class, () -> service.changeDuration(VehicleCategory.SUV, null));
    }
}
