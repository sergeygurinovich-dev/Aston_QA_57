package ex1;

public class Cat extends Animal {
    private static int catCount = 0; // счётчик только для котов

    private int appetite;    // сколько еды нужно коту, чтобы наесться
    private boolean isFull;  // сытость (по умолчанию false — голоден)

    public Cat(String name, int appetite) {
        super(name, 200, 0); // кот бегает до 200 м, плавать не умеет (0)
        this.appetite = appetite;
        this.isFull = false; // при создании кот голоден
        catCount++;
    }

    // Кот пытается покушать из переданной миски
    public void eat(Bowl bowl) {
        // Если кот ещё голоден и в миске хватило еды — он наедается
        if (!isFull && bowl.decreaseFood(appetite)) {
            isFull = true;
            System.out.println(name + " поел (" + appetite + " еды) и теперь сыт.");
        } else if (isFull) {
            System.out.println(name + " уже сыт и есть не стал.");
        } else {
            System.out.println(name + " не стал есть: в миске мало еды (нужно " + appetite + ", а есть " + bowl.getFoodAmount() + ").");
        }
    }

    public void printSatiety() {
        System.out.println("Кот " + name + " -> сытость: " + isFull);
    }

    public static int getCatCount() {
        return catCount;
    }
}