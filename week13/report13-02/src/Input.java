import java.util.Scanner;

public class Input {
    static Scanner keyboard = new Scanner(System.in);

    public static String readData() {
        System.out.print("영 문장 입력 : ");
        return keyboard.nextLine().toUpperCase();
    }
}