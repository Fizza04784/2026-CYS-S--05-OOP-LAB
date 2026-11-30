
public class Pacman {

    private int row;
    private int column;

    // Constructor
    public Pacman(int row, int column) {
        this.row = row;
        this.column = column;
    }

    // Get row position
    public int getRow() {
        return row;
    }

    // Get column position
    public int getColumn() {
        return column;
    }

    // Move Pacman
    public void move(char direction, GameBoard board) {

        int newRow = row;
        int newColumn = column;

        if (direction == 'W' || direction == 'w') {
            newRow--;
        }
        else if (direction == 'S' || direction == 's') {
            newRow++;
        }
        else if (direction == 'A' || direction == 'a') {
            newColumn--;
        }
        else if (direction == 'D' || direction == 'd') {
            newColumn++;
        }

        // Check if there is no wall
        if (!board.isWall(newRow, newColumn)) {
            row = newRow;
            column = newColumn;
        }
    }
}
