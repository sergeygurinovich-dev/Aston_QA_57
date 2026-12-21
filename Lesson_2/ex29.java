import java.util.Scanner;

/*Создать метод isLeapYear()*/
public class ex29 {
    public static void main(String[] args)
    {
        isLeapYear(); // вызов метода
    }

    static void isLeapYear() {
        System.out.println("ex. 2.9");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите  год: ");
        int year = scanner.nextInt();
        if (year % 400 == 0) {
            System.out.print("true");
        } else if (year % 100 == 0) {
            System.out.print("false");
        } else if (year % 4 == 0) {
            System.out.print("true");
        } else {
            System.out.print("false");
        }
    }
}