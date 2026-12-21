import java.util.Scanner;

/*Создать метод compareNumbers()*/
public class ex26 {
    public static void main(String[] args)
    {
        compareNumbers(); // вызов метода
    }
    public static void compareNumbers() {
        System.out.println("ex. 2.6");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите  целое число: ");
        int number1 = scanner.nextInt();
        if (number1 >= 0) {
            System.out.println("положительное число");
        }
        else {
            System.out.println("отрицательное число");        }
    }
}