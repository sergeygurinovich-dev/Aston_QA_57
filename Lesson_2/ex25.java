import java.util.Scanner;

/*Создать метод compareNumbers()*/
public class ex25 {
    public static void main(String[] args)
    {
        compareNumbers(); // вызов метода
    }
    public static void compareNumbers() {
        System.out.println("ex. 2.5");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите  целое число: ");
        int number1 = scanner.nextInt();
        System.out.print("Введите  целое число: ");
        int number2 = scanner.nextInt();
        int sum;
        sum = number1+number2;
        if (sum > 20) {
            System.out.println("false");
        } else if (sum < 10) {
            System.out.println("false");
        }
        else {
            System.out.println("true");
        }
    }
}