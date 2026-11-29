import java.util.Scanner;

public class Input {
    static Scanner keyboard = new Scanner(System.in);

    public static String[][] readData() {
        String[][] timetable = new String[5][6];

        for (int i = 0; i < timetable.length; i++) {
            for (int j = 0; j < timetable[i].length; j++) {
                boolean flag;

                do {
                    flag = false;
                    System.out.printf("%s %d교시 수업 입력 : ",
                            Compute.day[i], j + 1);
                    timetable[i][j] = keyboard.nextLine();

                    flag = Compute.check(timetable, i, j);

                    if (flag)
                        System.err.println("ERROR : 중복 입력");
                } while (flag);
            }
        }

        return timetable;
    }
}
