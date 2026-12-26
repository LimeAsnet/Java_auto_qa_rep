package homework;

public interface Shape {

    //Название фигуры
    String getName();

    // Площадь фигуры
    double getArea();

    // Дефолтный метод для периметра многоугольников(так как по заданию требуется именно реализовать дефолтный метод расчета,
    // то такой метод НЕ универсальный и подойдет только для расчета периметра многоугольнико. Для круга мы его переорпеделеим и реализуем логику внутри класса Круг)
    default double getPerimeter() {
        double[] sides = getSides();
        double sum = 0;
        for (double side : sides) {
            if (side <= 0) {
                throw new IllegalArgumentException("Сторона должна быть > 0");
            }
            sum += side;
        }
        return sum;
    }

    //каждая фигура возвращает длины своих сторон
    double[] getSides();

    //Цвет заливки (фона) фигуры
    String getFillColor();

    // Цвет границы фигуры
    String getBorderColor();

    default void printInfo() {
        System.out.println("Фигура:         " + getName());
        System.out.println("  Периметр:     " + String.format("%.2f", getPerimeter()));
        System.out.println("  Площадь:      " + String.format("%.2f", getArea()));
        System.out.println("  Цвет фона:    " + getFillColor());
        System.out.println("  Цвет границы: " + getBorderColor());
        System.out.println("----------------------------------------");
    }

}