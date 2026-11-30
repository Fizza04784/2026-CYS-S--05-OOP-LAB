

public class Ghost {

    private int row;
    private int column;

    // Constructor
    public Ghost(int row, int column) {
        this.row = row;
        this.column = column;
    }

    // Get row
    public int getRow() {
        return row;
    }

    // Get column
    public int getColumn() {
        return column;
    }

    // Move ghost
    public void move(GameBoard board) {

        int newRow = row;
        int newColumn = column;

        int direction = (int) (Math.random() * 4);

        if (direction == 0) {
            newRow--;
        }
        else if (direction == 1) {
            newRow++;
        }
        else if (direction == 2) {
            newColumn--;
        }
        else {
            newColumn++;
        }

        // Check wall before moving
        if (!board.isWall(newRow, newColumn)) {
            row = newRow;
            column = newColumn;
        }
    }

    // Check collision with Pacman
    public boolean caughtPacman(Pacman pacman) {

        return row == pacman.getRow() &&
                column == pacman.getColumn();
    }
}
