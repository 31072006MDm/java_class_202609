public class Main {
    public static void main(String[] args) {
        String text = Input.readData();
        String result = Compute.convert(text);

        Output.display(text, result);
    }
}