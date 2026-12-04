public class Process {
    public void sum(String[][][] grade, int[][][] score, int[][][] result) {
        int sumIndex = Macro.Result.SUM.getIndex();

        for (int c = 0; c < grade.length; c++) {
            for (int i = 0; i < grade[c].length; i++) {
                int total = 0;

                for (int s = 0; s < score[c][i].length; s++) {
                    total += score[c][i][s];
                }

                result[c][i][sumIndex] = total;
            }
        }
    }

    public void classRanking(String[][][] grade, int[][][] result) {
        int sumIndex = Macro.Result.SUM.getIndex();
        int rankIndex = Macro.Result.CLASSRANK.getIndex();

        for (int c = 0; c < grade.length; c++) {
            for (int i = 0; i < grade[c].length; i++) {
                int rank = 1;
                int total = result[c][i][sumIndex];

                for (int other = 0; other < grade[c].length; other++) {
                    if (result[c][other][sumIndex] > total) {
                        rank++;
                    }
                }

                result[c][i][rankIndex] = rank;
            }
        }
    }

    public void gradeRanking(String[][][] grade, int[][][] result) {
        int sumIndex = Macro.Result.SUM.getIndex();
        int rankIndex = Macro.Result.GRADERANK.getIndex();

        for (int c = 0; c < grade.length; c++) {
            for (int i = 0; i < grade[c].length; i++) {
                int rank = 1;
                int total = result[c][i][sumIndex];

                for (int otherClass = 0; otherClass < grade.length; otherClass++) {
                    for (int other = 0; other < grade[otherClass].length; other++) {
                        if (result[otherClass][other][sumIndex] > total) {
                            rank++;
                        }
                    }
                }

                result[c][i][rankIndex] = rank;
            }
        }
    }

    public void average(String[][][] grade, int[][][] result, float[][] avg) {
        int sumIndex = Macro.Result.SUM.getIndex();
        int subjectCount = Subject.values().length;

        for (int c = 0; c < grade.length; c++) {
            for (int i = 0; i < grade[c].length; i++) {
                avg[c][i] = (float) result[c][i][sumIndex] / subjectCount;
            }
        }
    }

    public void classAverage(String[][][] grade, float[][] avg, float[] classAvg) {
        for (int c = 0; c < grade.length; c++) {
            float total = 0;

            for (int i = 0; i < grade[c].length; i++) {
                total += avg[c][i];
            }

            classAvg[c] = total / grade[c].length;
        }
    }
}