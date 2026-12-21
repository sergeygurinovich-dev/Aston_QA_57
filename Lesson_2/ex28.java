import java.util.Scanner;

/*Создать метод printString()*/
public class ex28 {
    public static void main(String[] args)
    {
        printString(); // вызов метода
    }
    public static void printString() {
        System.out.println("ex. 2.8");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите  строку: ");
        String stroka = scanner.nextLine();
        System.out.print("Введите  целое число: ");
        int number1 = scanner.nextInt();
        for (int i=0;  i < number1; i++) {
            System.out.println(stroka);
        }
    }
}