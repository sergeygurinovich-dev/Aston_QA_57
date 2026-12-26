package ex1;

public class Bowl {
    private int foodAmount; // текущее количество еды в миске

    public Bowl(int foodAmount) {
        // Защита от создания миски с отрицательным количеством еды
        this.foodAmount = Math.max(foodAmount, 0);
    }

    // Метод уменьшения еды: возвращает true, если еды хватило, и false, если мало
    public boolean decreaseFood(int amount) {
        if (amount > 0 && foodAmount >= amount) {
            foodAmount -= amount;
            return true;
        }
        return false; // еды не хватило — миску не трогаем
    }

    // Метод добавления еды в миску
    public void addFood(int amount) {
        if (amount > 0) {
            foodAmount += amount;
            System.out.println("В миску добавили " + amount + " еды. Теперь в ней: " + foodAmount);
        }
    }

    public int getFoodAmount() {
        return foodAmount;
    }
}