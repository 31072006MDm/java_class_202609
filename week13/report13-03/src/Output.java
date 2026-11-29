public class Output {
    public static void display(int[][] data) {
        display();

        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++)
                System.out.printf("%4d", data[i][j]);

            System.out.println();
        }

        display();
    }

    private static void display() {
        System.out.println("************************");
    }
}