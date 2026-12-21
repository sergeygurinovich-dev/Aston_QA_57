/*Создать метод printColor()*/
public class ex23 {
    public static void main(String[] args)
    {
        printColor(); // вызов метода
    }
    public static void printColor() {
        System.out.println("ex. 2.3");
        int value = 13;
        if (value <= 0) {
            System.out.println("Красный");
        } else if (value > 100) {  // Removed semicolon, changed to else if
            System.out.println("Зеленый");
        } else {
            System.out.println("Желтый");
        }
    }
}