package homework;

import java.time.LocalTime;

public class Park {

    private String name;
    private Attraction[] attractions;
    private int countOfAttractions;

    public Park(String name, int capacity) {

        this.name = name;
        this.attractions = new Attraction[capacity];
        this.countOfAttractions = 0;
    }

    public boolean addAttraction(String attractionName,
                                 LocalTime openTime,
                                 LocalTime closeTime,
                                 int price) {

        if (countOfAttractions >= attractions.length) {
            return false;
        }

        attractions[countOfAttractions] = new Attraction(attractionName, openTime, closeTime, price);
        countOfAttractions++;

        return true;
    }

    public void printInfo() {
        System.out.println("Парк: " + name);
        System.out.println("Количество аттракционов: " + countOfAttractions);
        System.out.println("========================================");
        for (int i = 0; i < countOfAttractions; i++) {
            attractions[i].printInfo();
        }
    }

    public class Attraction {

        private String name;
        private LocalTime openTime;
        private LocalTime closeTime;
        private int price;

        public Attraction(String name,
                          LocalTime openTime,
                          LocalTime closeTime,
                          int price) {

            this.name = name;
            this.openTime = openTime;
            this.closeTime = closeTime;
            this.price = price;

            this.validate();
        }

        private void validate() {
            if (this.name == null || this.name.isBlank()) {
                throw new IllegalArgumentException("Название не может быть пустым");
            }
            if (this.openTime == null || this.closeTime == null) {
                throw new IllegalArgumentException("Время работы должно быть задано");
            }
            if (!this.openTime.isBefore(this.closeTime)) {
                throw new IllegalArgumentException("Время открытия (" + this.openTime + ") должно быть раньше " + "времени закрытия (" + this.closeTime + ")");
            }
            if (this.price == 0 || this.price < 0) {
                throw new IllegalArgumentException("Стоимость не может быть отрицательной");
            }
        }

        public void printInfo() {
            System.out.println("Аттракцион:    " + name);
            System.out.println(String.format("Время работы: с %s по %s", openTime, closeTime));
            System.out.println("Стоимость:     " + price + " руб.");
            System.out.println("----------------------------------------");
        }
    }
}