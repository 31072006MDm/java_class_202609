public class Macro {
    public enum Student {
        ID, NAME
    }

    public enum Result {
        SUM(0), CLASSRANK(1), GRADERANK(2);

        private final int index;

        Result(int index) {
            this.index = index;
        }

        public int getIndex() {
            return index;
        }
    }
}