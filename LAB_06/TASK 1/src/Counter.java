public class Counter {
    private int value;
    private int limit;

    public Counter(int limit) {
        this.limit = limit;
        value = 0;
    }

    public void increment() {
        value++;

        if (value > limit) {
            value = 0;
        }
    }

    public void set(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public String toString() {
        if (value < 10) {
            return "0" + value;
        }
        return "" + value;
    }
}

