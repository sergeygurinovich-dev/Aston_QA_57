import java.util.Scanner;

/*Создать метод fillMatrix()*/
public class ex214 {
    public static void main(String[] args)
    {
        fillMatrix(); // вызов метода
    }
    public static void fillMatrix() {
        System.out.println("ex. 2.14");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите длину массива: ");
        int len  = scanner.nextInt();
        System.out.print("Введите  начальное значение: ");
        int initialValue = scanner.nextInt();
        int nums [] = new int [len];
        int size = nums.length;
        for (int i = 0; i <= size-1; i++) {
            System.out.println(nums[i]=initialValue);
        }
    }
}