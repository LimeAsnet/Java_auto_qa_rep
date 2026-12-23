package homework;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Product {
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private String name;
    private String productionDate;
    private String manufacturer;
    private String country;
    private int price;
    private boolean reserved;

    public Product(String  name,
                   String  productionDate,
                   String  manufacturer,
                   String  country,
                   int     price,
                   boolean reserved) {

        this.name = name;
        this.productionDate = productionDate;
        this.manufacturer = manufacturer;
        this.country = country;
        this.price = price;
        this.reserved = reserved;

        this.validate();
    }

    private void validate() {

        requireText(this.name,           "Название");
        requireText(this.productionDate, "Дата производства");
        requireText(this.manufacturer,   "Производитель");
        requireText(this.country,        "Страна происхождения");

        try {
            LocalDate.parse(productionDate, DATE_FMT);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                    "Дата производства («" + productionDate +
                            "») должна быть в формате dd.MM.yyyy", e);
        }

        if (price < 0) {
            throw new IllegalArgumentException(
                    "Цена не может быть отрицательной: " + price);
        }
    }

    private static void requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    fieldName + " не может быть пустым");
        }
    }

    public void printInfo(){
        System.out.println(this);
    }

    @Override
    public String toString() {
        return String.format(
                "Название: %s | Дата производства: %s | Производитель: %s | " +
                        "Страна происхождения: %s | Цена: %d | Забронирован: %b",
                name, productionDate, manufacturer, country, price, reserved);
    }
}
