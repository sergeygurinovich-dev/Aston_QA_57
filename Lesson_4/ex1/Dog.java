package ex1;

public class Dog extends Animal {
    private static int dogCount = 0; // счётчик только для собак

    public Dog(String name) {
        // Вызываем конструктор родителя (ex1.Animal) с лимитами собаки
        super(name, 500, 10);
        dogCount++;
    }

    public static int getDogCount() {
        return dogCount;
    }
}