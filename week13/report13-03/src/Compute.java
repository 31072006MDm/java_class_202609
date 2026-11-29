public class Compute {
    public static int[][] multiple(int[][] data) {
        int[][] result = new int[4][4];

        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[i].length; j++) {
                if (i < 2 && j < 2)
                    result[i][j] = data[i][j];
                else if (i < 2 && j >= 2)
                    result[i][j] = data[i][j - 2] * 2;
                else if (i >= 2 && j < 2)
                    result[i][j] = data[i - 2][j] * 3;
                else
                    result[i][j] = data[i - 2][j - 2] * 4;
            }
        }

        return result;
    }
}