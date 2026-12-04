public class Main {
    public static void main(String[] args) {
        String[][] class1 = {
                {"0501003", "홍길동"},
                {"0501007", "최순실"},
                {"0501013", "박주영"},
                {"0501024", "박찬호"},
                {"0501026", "이순신"}
        };

        String[][] class2 = {
                {"0502003", "김철수"},
                {"0502007", "이영희"},
                {"0502013", "강감찬"},
                {"0502024", "유관순"},
                {"0502026", "안중근"},
                {"0502037", "정세종"},
                {"0502045", "장영실"}
        };

        String[][][] grade = {class1, class2};
        Input input = new Input();

        if (args.length > 0 && args[0].equals("--manual")) {
            grade = input.readStudents(2, 10);
        }

        int size = 0;
        for (int c = 0; c < grade.length; c++) {
            if (grade[c].length > size) {
                size = grade[c].length;
            }
        }

        int[][][] score = new int[grade.length][size][Subject.values().length];
        int[][][] result = new int[grade.length][size][Macro.Result.values().length];
        float[][] avg = new float[grade.length][size];
        float[] classAvg = new float[grade.length];

        input.readData(grade, score);

        Process process = new Process();
        process.sum(grade, score, result);
        process.classRanking(grade, result);
        process.gradeRanking(grade, result);
        process.average(grade, result, avg);
        process.classAverage(grade, avg, classAvg);

        Output output = new Output();
        output.display(grade, score, result, avg, classAvg);
    }
}