import com.sun.tools.javac.Main;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Input {

    protected int[] readData(int length) throws IOException {
        Scanner keyboard = new Scanner(System.in);
        int[] score = new int[length];

        int count = 0;
        while (count < length) {
            try {
                System.out.printf("%s ingresa tu puntaje : ", Subject.values()[count]);
                score[count] = keyboard.nextInt();

                if (score[count] <= 0 || score[count] >= 100) {
                    System.err.print("ERROR : 0 ~ 100");
                    System.in.read();
                } else {
                    count++;
                }
            } catch (InputMismatchException e) {
                keyboard.nextLine();
                System.err.print("ERROR : no es un numero");
                System.in.read();
            }
        }
        return score;

    }
}