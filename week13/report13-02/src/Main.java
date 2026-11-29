public class Main {
    public static void main(String[] args) {
        int[][] data = Input.readData();
        int[][] result = Compute.multiple(data);

        Output.display(result);
    }
}