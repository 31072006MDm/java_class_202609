public class Compute {
    public static String[] day = {
            "월요일", "화요일", "수요일", "목요일", "금요일"
    };

    public static boolean check(String[][] timetable, int row, int column) {
        for (int i = 0; i <= row; i++) {
            for (int j = 0; j < timetable[i].length; j++) {
                if (i == row && j >= column)
                    break;

                if (timetable[row][column].equals(timetable[i][j]))
                    return true;
            }
        }

        return false;
    }
}