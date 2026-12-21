/*Создать метод massiveReplace()*/
public class ex210 {
    public static void main(String[] args) {
        massiveReplace(); // вызов метода
    }

    public static void massiveReplace() {
        System.out.println("ex. 2.10");
        int nums [] =  {1, 1, 0, 0, 1, 0, 1, 1, 0, 0 };
        int size = nums.length;
        for (int i = 0; i <= size-1; i++) {
            if (nums[i] == 0) {
                nums[i] = 1;
            }
            else nums[i] = 0;

            System.out.println(nums[i]);
        }
    }
}