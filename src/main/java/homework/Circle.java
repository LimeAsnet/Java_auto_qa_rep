package homework;

public class Circle implements Shape {

    private final double radius;
    private final String fillColor;
    private final String borderColor;

    public Circle(double radius, String fillColor, String borderColor) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Радиус должен быть положительным: " + radius);
        }
        this.radius = radius;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    @Override
    public String getName() {
        return "Круг";
    }

    @Override
    public double getArea() {
        return Math.PI * (radius * radius);
    }
    //Переопределили метод для расчета периметра, так как универсально для круга его не посчитать. Реализовываем метод внутри данного класса
    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
    //Данный метод нам не нужен, но по правилам обязывает его реализовать.
    @Override
    public double[] getSides() {
        return null;
    }

    @Override
    public String getFillColor() {
        return fillColor;
    }

    @Override
    public String getBorderColor() {
        return borderColor;
    }
}