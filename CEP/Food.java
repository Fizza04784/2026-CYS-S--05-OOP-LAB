
public class Food {

    private int row;
    private int column;
    private boolean collected;

    // Constructor
    public Food(int row, int column) {
        this.row = row;
        this.column = column;
        this.collected = false;
    }

    // Get row
    public int getRow() {
        return row;
    }

    // Get column
    public int getColumn() {
        return column;
    }

    // Check if food is collected
    public boolean isCollected() {
        return collected;
    }

    // Collect food
    public void collect() {
        collected = true;
    }
}

