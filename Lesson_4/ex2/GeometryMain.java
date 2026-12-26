package ex2;

public class GeometryMain {
    public static void main(String[] args) {
        Shape circle = new Circle(5.0, "Красный", "Чёрный");
        Shape rectangle = new Rectangle(4.0, 6.0, "Синий", "Белый");
        Shape triangle = new Triangle(3.0, 4.0, 5.0, "Зелёный", "Жёлтый");

        System.out.println("--- Корректные фигуры ---");
        circle.printInfo();
        rectangle.printInfo();
        triangle.printInfo();

        System.out.println("\n--- Проверка некорректных данных ---");
        try {
            new Circle(-3.0, "Красный", "Чёрный");
        } catch (IllegalArgumentException e) {
            System.out.println("Круг: " + e.getMessage());
        }

        try {
            new Rectangle(0, 5.0, "Синий", "Белый");
        } catch (IllegalArgumentException e) {
            System.out.println("Прямоугольник: " + e.getMessage());
        }

        try {
            new Triangle(1.0, 2.0, 10.0, "Серый", "Чёрный");
        } catch (IllegalArgumentException e) {
            System.out.println("Треугольник: " + e.getMessage());
        }
    }
}


