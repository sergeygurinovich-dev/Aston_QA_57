/*Создать метод checkSumSign()*/
public class ex22 {
    public static void main(String[] args)
    {
        checkSumSign(); // вызов метода
    }
    public static void checkSumSign() {
        System.out.println("ex. 2.2");
        int var1=13;
        int var2=-37;
        int sum;
        sum = var1 + var2;
        if (sum >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }
    }