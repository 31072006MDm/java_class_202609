public class Output {
    protected void display(int[] score, int sum) {
        for (int i = 0; i < score.length; i++)
            System.out.printf("%s puntaje : %d puntos\n",
                    Subject.values()[i], score[i]);
        System.out.println("puntaje total : " + sum + " puntos");
    }
}