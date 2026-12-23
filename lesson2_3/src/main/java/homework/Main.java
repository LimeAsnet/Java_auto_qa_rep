package homework;

import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
       //1-2. Создать массив из 5 товаров.  Демонстрируем созданный класс из задаания 1-2 и вывод данных в консоль по каждому товару
        Product[] productsArray = new Product[5];

        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5599, true);
        productsArray[1] = new Product("iPhone 10 Pro", "10.09.2024",
                "Apple Inc.", "USA", 7999, false);
        productsArray[2] = new Product("Xiaomi Redmi 14", "15.01.2021",
                "Xiaomi Corp.", "China", 2199, false);
        productsArray[3] = new Product("Google Pixel 99", "20.08.2023",
                "Google LLC", "USA", 6499, true);
        productsArray[4] = new Product("OnePlus 51", "05.01.2026",
                "OnePlus Tech.", "China", 4299, false);

        System.out.println("=== Товары ===");
        for (int i = 0; i < productsArray.length; i++) {
            productsArray[i].printInfo();
        }
        // 3. Парк с внутренним классом Attraction
        Park park = new Park("Московский", 3);
        park.addAttraction("Колесо обозрения", LocalTime.of(10,15),LocalTime.of(20,15), 500);
        park.addAttraction("Картинг", LocalTime.of(12,11),LocalTime.of(18,10), 270);
        park.addAttraction("Карусель", LocalTime.of(9,45), LocalTime.of(17,25), 700);

        System.out.println();
        park.printInfo();

        // Обращение к внутреннему классу
        Park.Attraction first = new Park("Пушкина", 1).new Attraction("Дом привидений", LocalTime.of(9,45), LocalTime.of(17,25), 700);
        System.out.println();
        first.printInfo();
    }
}