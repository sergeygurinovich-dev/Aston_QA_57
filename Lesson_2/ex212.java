/*Создать метод massiveReplace()*/
public class ex212 {
    public static void main(String[] args) {
        massiveReplace2(); // вызов метода
    }

    public static void massiveReplace2() {
        System.out.println("ex. 2.12");
        int nums [] =  {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        int size = nums.length;
        for (int i = 0; i <= size-1; i++) {
            if (nums[i] < 6) {
                nums[i] = nums[i]*2;
            }
            System.out.println(nums[i]);
        }
    }
}