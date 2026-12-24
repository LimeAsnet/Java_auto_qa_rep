package homework;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Product {
    private static final DateTimeFormatter DateFormat = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private String name;
    private LocalDate productionDate;
    private String manufacturer;
    private String country;
    private int price;
    private boolean reserved;

    public Product(String name,
                   String productionDate,
                   String manufacturer,
                   String country,
                   int price,
                   boolean reserved) {

        this.name = name;
        this.productionDate = this.parseProductionDate(productionDate);
        this.manufacturer = manufacturer;
        this.country = country;
        this.price = price;
        this.reserved = reserved;

        this.validate();
    }

    private LocalDate parseProductionDate(String productionDate) {
        LocalDate productionDateLocal;

        try {
            productionDateLocal = LocalDate.parse(productionDate, DateFormat);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Дата производства («" + productionDate + "») должна быть в формате dd.MM.yyyy", e);
        }

        return productionDateLocal;
    }

    private void validate() {

        requireText(this.name, "Название");
        requireText(this.manufacturer, "Производитель");
        requireText(this.country, "Страна происхождения");

        if (price < 0) {
            throw new IllegalArgumentException("Цена не может быть отрицательной: " + price);
        }
    }

    private static void requireText(String value, String fieldName) {

        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " не может быть пустым");
        }
    }

    public void printInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return String.format("Название: %-20s | Дата производства: %-10s | Производитель: %-15s | Страна происхождения: %-10s | Цена: %-6d | Забронирован: %b",
                name, productionDate.format(DateFormat), manufacturer, country, price, reserved);
    }
}
