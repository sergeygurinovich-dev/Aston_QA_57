/*Создать метод massiveReplace()*/
public class ex213 {
    public static void main(String[] args) {
        fillDiag(); // вызов метода
    }

    public static void fillDiag() {
        System.out.println("ex. 2.13");
        int size = 5;
        int[][] table = new int[size][size]; // по умолчанию заполнен нулями

        for (int i = 0; i < size; i++) {
            table[i][i] = 1;
            table[i][size - 1 - i] = 1;
        }

        // Вывод матрицы для проверки
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(table[i][j] + " ");
            }
            System.out.println();
        }
    }
}