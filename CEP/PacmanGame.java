
import java.util.Scanner;

public class PacmanGame {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create objects
        GameBoard board = new GameBoard();

        Pacman pacman = new Pacman(1, 1);

        Ghost ghost = new Ghost(5, 11);

        int score = 0;

        String status = "RUNNING";

        // Game loop
        while (status.equals("RUNNING")) {

            // Display game
            System.out.println("\n========== PACMAN GAME ==========");

            board.displayBoard(pacman, ghost);

            System.out.println("Score: " + score);

            System.out.println("Status: " + status);

            System.out.println("\nW = Up");
            System.out.println("S = Down");
            System.out.println("A = Left");
            System.out.println("D = Right");
            System.out.println("Q = Quit");

            System.out.print("Enter your move: ");

            String command = input.nextLine();

            if (command.isEmpty()) {
                System.out.println("Please enter a command.");
                continue;
            }

            char direction = Character.toUpperCase(
                    command.charAt(0)
            );

            // Quit game
            if (direction == 'Q') {
                System.out.println("You quit the game!");
                break;
            }

            // Check valid input
            if (direction != 'W' &&
                    direction != 'A' &&
                    direction != 'S' &&
                    direction != 'D') {

                System.out.println("Invalid command!");
                continue;
            }

            // Move Pacman
            pacman.move(direction, board);

            // Collect food
            if (board.collectFood(
                    pacman.getRow(),
                    pacman.getColumn())) {

                score += 10;
            }

            // Check if ghost catches Pacman
            if (ghost.caughtPacman(pacman)) {
                status = "GAME OVER";
                continue;
            }

            // Move ghost
            ghost.move(board);

            // Check collision again
            if (ghost.caughtPacman(pacman)) {
                status = "GAME OVER";
            }

            // Check winning condition
            if (!board.hasFood()) {
                status = "WON";
            }
        }

        // Final result
        System.out.println("\n========== GAME RESULT ==========");

        System.out.println("Final Score: " + score);

        if (status.equals("WON")) {
            System.out.println("Congratulations! You won!");
        }
        else if (status.equals("GAME OVER")) {
            System.out.println("The ghost caught you! Game Over!");
        }
        else {
            System.out.println("Thanks for playing!");
        }

        input.close();
    }
}

