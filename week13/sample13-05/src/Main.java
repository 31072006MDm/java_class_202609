//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws IOException {
        int[] score;
        int sum;

        Input input = new Input();
        score = input.readData(Subject.values().length);

        Compute compute = new Compute();
        sum = compute.calcTotal(score);

        Output output = new Output();
        output.display(score, sum);
    }

