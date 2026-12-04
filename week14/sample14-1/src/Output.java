public class Output {
    private void line() {
        System.out.println("-----------------------------------------------------------------------");
    }

    public void display(String[][][] grade, int[][][] score, int[][][] result,
                        float[][] avg, float[] classAvg) {
        int classRankIndex = Macro.Result.CLASSRANK.getIndex();

        for (int c = 0; c < grade.length; c++) {
            System.out.printf("%n%d반 성적 결과%n", c + 1);
            line();
            System.out.println("학번 | 이름 | 국어 | 영어 | 수학 | 총점 | 평균 | 반등수 | 학년등수");
            line();

            for (int rank = 1; rank <= grade[c].length; rank++) {
                for (int i = 0; i < grade[c].length; i++) {
                    if (result[c][i][classRankIndex] == rank) {
                        System.out.printf(
                                "%8s | %-8s | %3d | %3d | %3d | %3d | %6.2f | %3d | %3d%n",
                                grade[c][i][Macro.Student.ID.ordinal()],
                                grade[c][i][Macro.Student.NAME.ordinal()],
                                score[c][i][Subject.KOR.ordinal()],
                                score[c][i][Subject.ENG.ordinal()],
                                score[c][i][Subject.MATH.ordinal()],
                                result[c][i][Macro.Result.SUM.getIndex()],
                                avg[c][i],
                                result[c][i][classRankIndex],
                                result[c][i][Macro.Result.GRADERANK.getIndex()]);
                    }
                }
            }

            line();
            System.out.printf("반 평균: %.2f%n", classAvg[c]);
        }
    }
}