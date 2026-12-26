package ex1;

public class Main {
    public static void main(String[] args) {
        // 1. Проверка бега и плавания
        Dog dogBobik = new Dog("Бобик");
        dogBobik.run(150);
        dogBobik.run(600);
        dogBobik.swim(8);
        dogBobik.swim(15);

        System.out.println();

        Cat catBarsik = new Cat("Барсик", 15);
        catBarsik.run(180);
        catBarsik.run(250);
        catBarsik.swim(5);

        System.out.println();

        // 2. Создаём массив котов и миску с едой
        Cat[] cats = {
                catBarsik,
                new Cat("Мурзик", 20),
                new Cat("Рыжик", 10),
                new Cat("Снежок", 12)
        };

        Bowl bowl = new Bowl(35); // в миске 35 единиц еды
        System.out.println("В миске изначально: " + bowl.getFoodAmount() + " еды.\n");

        // Просим всех котов покушать из одной миски
        for (Cat cat : cats) {
            cat.eat(bowl);
        }

        System.out.println("\n--- Информация о сытости котов ---");
        for (Cat cat : cats) {
            cat.printSatiety();
        }
        System.out.println("Остаток еды в миске: " + bowl.getFoodAmount() + "\n");

        // 3. Добавляем еду в миску и кормим оставшихся голодных котов
        bowl.addFood(30);
        for (Cat cat : cats) {
            cat.eat(bowl);
        }

        System.out.println("\n--- Сытость после досыпания корма ---");
        for (Cat cat : cats) {
            cat.printSatiety();
        }

        // 4. Вывод подсчёта созданных животных
        System.out.println("\n--- Статистика ---");
        System.out.println("Всего собак: " + Dog.getDogCount());
        System.out.println("Всего котов: " + Cat.getCatCount());
        System.out.println("Всего животных: " + Animal.getAnimalCount());
    }
}