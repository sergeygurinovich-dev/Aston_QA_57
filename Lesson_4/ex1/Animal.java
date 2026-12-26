package ex1;

public class Animal {
    // protected позволяет наследникам (ex1.Cat и ex1.Dog) напрямую видеть эти поля
    protected String name;
    protected int maxRunDistance;
    protected int maxSwimDistance;

    // static — одна общая переменная на весь класс для подсчёта всех животных
    private static int animalCount = 0;

    public Animal(String name, int maxRunDistance, int maxSwimDistance) {
        this.name = name;
        this.maxRunDistance = maxRunDistance;
        this.maxSwimDistance = maxSwimDistance;
        animalCount++; // увеличиваем счётчик при создании любого животного
    }

    public void run(int distance) {
        if (distance > 0 && distance <= maxRunDistance) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не смог пробежать " + distance + " м. (лимит: " + maxRunDistance + " м.)");
        }
    }

    public void swim(int distance) {
        if (maxSwimDistance == 0) {
            System.out.println(name + " не умеет плавать.");
        } else if (distance > 0 && distance <= maxSwimDistance) {
            System.out.println(name + " проплыл " + distance + " м.");
        } else {
            System.out.println(name + " не смог проплыть " + distance + " м. (лимит: " + maxSwimDistance + " м.)");
        }
    }

    public static int getAnimalCount() {
        return animalCount;
    }
}