/*Создать метод fillMassive()*/
public class ex211 {
    public static void main(String[] args) {
        fillMassive(); // вызов метода
    }

    public static void fillMassive() {
        System.out.println("ex. 2.11");
        int nums [] = new int [100];
        int size = nums.length;
        for (int i = 0; i <= size-1; i++) {
                nums[i] = i+1;
            System.out.println(nums[i]);
        }
    }
}