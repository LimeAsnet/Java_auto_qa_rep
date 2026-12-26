package homework;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //1 задание Создаем животных
        Dog bobik = new Dog("Бобик");
        Cat tuzik = new Cat("Тузик");
        Cat gendolf = new Cat("Гендольф");
        Cat matroskin = new Cat("Матроскин");

        System.out.println(String.valueOf('_').repeat(60));
        System.out.println("Собака бегает и плавает");
        bobik.run(150);
        bobik.swim(5);
        bobik.swim(15);

        System.out.println(String.valueOf('_').repeat(60));
        System.out.println("Кот бегает и плавает");
        tuzik.run(150);
        tuzik.run(250);
        tuzik.swim(5);

        //Создаем миску и наполяем ее едой
        System.out.println(String.valueOf('_').repeat(60));
        Bowl bowl = new Bowl(25);
        Cat[] cats = {tuzik, gendolf, matroskin};
        System.out.println("Коты едят порциями");
        for (Cat cat : cats) {
            cat.eat(bowl, 10);
        }
        System.out.println(String.valueOf('_').repeat(60));
        System.out.println("Остаток в миске: " + bowl.getFoodAmount());
        System.out.println("Информация о сытости каждого кота, если кот сыт, то выводим true в проивном случае false");
        for (Cat cat : cats) {
            System.out.println(cat.getName() + " сыт? " + cat.isSatiety());
        }
        System.out.println(String.valueOf('_').repeat(60));
        bowl.addFood(20);
        System.out.println("Добавили еду. В миске: " + bowl.getFoodAmount());
        System.out.println("Пытаемся повторно накормить котов, если кот уже сыт он не ест");

        for (Cat cat : cats) {
            cat.eat(bowl, 10);
        }
        System.out.println(String.valueOf('_').repeat(60));
        System.out.println("Информация о сытости каждого кота, если кот сыт, то выводим true в проивном случае false");

        for (Cat cat : cats) {
            System.out.println(cat.getName() + " сыт? " + cat.isSatiety());
        }

        System.out.println(String.valueOf('_').repeat(60));
        System.out.println("Информация о колличестве созданных животных");
        System.out.println("Животных создано: " + Animal.getAnimalsCount());
        System.out.println("Собак создано: " + Dog.getDogsCount());
        System.out.println("Котов создано: " + Cat.getCatsCount());
        System.out.println(String.valueOf('_').repeat(60));
        System.out.println();
        //2 задание
        System.out.println("Информация о фигурах и их расчетных характеристик");
        Shape[] shapes = {
                new Circle(5, "красный", "чёрный"),
                new Rectangle(4, 6, "синий", "серый"),
                new Triangle(3, 4, 5, "зелёный", "белый")
        };

        for (Shape figure : shapes) {
            figure.printInfo();
        }
    }
}