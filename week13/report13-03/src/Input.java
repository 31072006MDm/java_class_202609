import java.util.Scanner;

public class Input {
    static Scanner keyboard = new Scanner(System.in);

    public static int[][] readData() {
        int[][] data = new int[2][2];

        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%d행 %d열 입력 : ", i + 1, j + 1);
                data[i][j] = keyboard.nextInt();
            }
        }

        return data;
    }
}