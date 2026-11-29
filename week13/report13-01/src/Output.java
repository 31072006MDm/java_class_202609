public class Output {
    public static void display(String[][] timetable) {
        display();
        System.out.println("        월   화   수   목   금");
        display();

        for (int j = 0; j < timetable[0].length; j++) {
            System.out.printf("%d교시 ", j + 1);

            for (int i = 0; i < timetable.length; i++)
                System.out.printf("%5s ", timetable[i][j]);

            System.out.println();
        }

        display();
    }

    private static void display() {
        System.out.println("***************************************");
    }
}