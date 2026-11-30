
import java.util.ArrayList;

public class GameBoard {

    private char[][] maze;
    private ArrayList<Food> foods;

    // Constructor
    public GameBoard() {

        String[] map = {
                "#############",
                "#...........#",
                "#.###.###...#",
                "#...........#",
                "#...###.....#",
                "#...........#",
                "#############"
        };

        maze = new char[map.length][map[0].length()];
        foods = new ArrayList<>();

        // Create maze and food
        for (int row = 0; row < map.length; row++) {

            for (int col = 0; col < map[row].length(); col++) {

                char symbol = map[row].charAt(col);

                if (symbol == '.') {

                    maze[row][col] = ' ';

                    foods.add(new Food(row, col));

                } else {

                    maze[row][col] = symbol;
                }
            }
        }
    }

    // Display complete game board
    public void displayBoard(Pacman pacman, Ghost ghost) {

        for (int row = 0; row < maze.length; row++) {

            for (int col = 0; col < maze[row].length; col++) {

                if (row == pacman.getRow() &&
                        col == pacman.getColumn()) {

                    System.out.print("P");

                }
                else if (row == ghost.getRow() &&
                        col == ghost.getColumn()) {

                    System.out.print("G");

                }
                else if (maze[row][col] == '#') {

                    System.out.print("#");

                }
                else {

                    boolean foodFound = false;

                    for (Food food : foods) {

                        if (food.getRow() == row &&
                                food.getColumn() == col &&
                                !food.isCollected()) {

                            System.out.print(".");
                            foodFound = true;
                            break;
                        }
                    }

                    if (!foodFound) {
                        System.out.print(" ");
                    }
                }
            }

            System.out.println();
        }
    }

    // Check wall
    public boolean isWall(int row, int col) {

        if (row < 0 || row >= maze.length ||
                col < 0 || col >= maze[0].length) {

            return true;
        }

        return maze[row][col] == '#';
    }

    // Collect food
    public boolean collectFood(int row, int col) {

        for (Food food : foods) {

            if (food.getRow() == row &&
                    food.getColumn() == col &&
                    !food.isCollected()) {

                food.collect();

                return true;
            }
        }

        return false;
    }

    // Check remaining food
    public boolean hasFood() {

        for (Food food : foods) {

            if (!food.isCollected()) {

                return true;
            }
        }

        return false;
    }
}




