package ex2;

public interface Shape {
    // Обязательные методы, которые должна реализовать каждая фигура
    double getPerimeter();
    double getArea();
    String getFillColor();
    String getBorderColor();

    // Дефолтный метод расчёта периметра как суммы переданных сторон (подходит для многоугольников)
    default double calculatePerimeter(double... sides) {
        double sum = 0;
        for (double side : sides) {
            sum += side;
        }
        return sum;
    }

    // Дефолтный метод вывода всех характеристик фигуры в консоль
    default void printInfo() {
        System.out.printf("Периметр: %.2f | Площадь: %.2f | Цвет фона: %s | Цвет границ: %s%n",
                getPerimeter(), getArea(), getFillColor(), getBorderColor());
    }
}

