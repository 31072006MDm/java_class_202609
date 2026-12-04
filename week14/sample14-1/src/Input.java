import java.util.Scanner;

public class Input {
    private final Scanner keyboard = new Scanner(System.in);

    public String[][][] readStudents(int classCount, int maxStudents) {
        String[][][] grade = new String[classCount][][];

        for (int c = 0; c < classCount; c++) {
            System.out.printf("%d반 학생 수 (%d~%d): ", c + 1, 1, maxStudents);
            int count = readInt(1, maxStudents);
            keyboard.nextLine();

            grade[c] = new String[count][Macro.Student.values().length];

            for (int i = 0; i < count; i++) {
                System.out.printf("(%d/%d) 학번: ", i + 1, count);
                grade[c][i][Macro.Student.ID.ordinal()] = keyboard.nextLine().trim();

                System.out.printf("(%d/%d) 이름: ", i + 1, count);
                grade[c][i][Macro.Student.NAME.ordinal()] = keyboard.nextLine().trim();
            }
        }

        return grade;
    }

    public void readData(String[][][] grade, int[][][] score) {
        Subject[] subjects = Subject.values();

        for (int c = 0; c < grade.length; c++) {
            System.out.printf("%n======= %d반 성적 입력 =======%n", c + 1);

            for (int i = 0; i < grade[c].length; i++) {
                String name = grade[c][i][Macro.Student.NAME.ordinal()];

                for (int s = 0; s < subjects.length; s++) {
                    System.out.printf("(%d/%d) %s님의 %s 성적 입력: ",
                            i + 1, grade[c].length, name, subjects[s].getName());
                    score[c][i][s] = readInt(0, 100);
                }

                System.out.println();
            }
        }
    }

    private int readInt(int min, int max) {
        while (keyboard.hasNext()) {
            if (keyboard.hasNextInt()) {
                int value = keyboard.nextInt();

                if (value >= min && value <= max) {
                    return value;
                }
            } else {
                keyboard.next();
            }

            System.out.printf("ERROR: %d~%d 사이의 정수를 입력하세요. 다시 입력: ", min, max);
        }

        throw new IllegalStateException("입력이 끝났습니다.");
    }
}