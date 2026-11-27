import java.util.Random;
import java.util.Scanner;

class ObstacleMap {
    public boolean isObstacle(int x, int y) {
        return x == 1 && y == 2;
    }
}
class DirectedWalker {
    int x = 0, y = 0;
    ObstacleMap map;
    DirectedWalker(ObstacleMap map) {
        this.map = map;
    }
    void move(char direction) {
        int newX = x, newY = y;
        if (direction == '^') newY++;
        else if (direction == 'v') newY--;
        else if (direction == '>') newX++;
        else if (direction == '<') newX--;
        if (!map.isObstacle(newX, newY)) {
            x = newX;
            y = newY;
        } else {
            System.out.println("Ali encounters a hurdle!");
        }
    }
}
class RandomWalker {
    int x = 0, y = 0;
    ObstacleMap map;
    Random random = new Random();
    RandomWalker(ObstacleMap map) {
        this.map = map;
    }
    void moveRandomly() {
        int direction = random.nextInt(4);
        int newX = x, newY = y;
        if (direction == 0) newY++;
        else if (direction == 1) newY--;
        else if (direction == 2) newX++;
        else newX--;
        if (!map.isObstacle(newX, newY)) {
            x = newX;
            y = newY;
        }
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ObstacleMap map = new ObstacleMap();
        DirectedWalker ali = new DirectedWalker(map);
        RandomWalker hassan = new RandomWalker(map);
        while (true) {
            System.out.print("Enter direction for Ali (^, v, <, >) or q to quit: ");
            char direction = input.next().charAt(0);
            if (direction == 'q' || direction == 'Q') {
                break;
            }
            ali.move(direction);
            hassan.moveRandomly();
            System.out.println("Ali's location: " + ali.x + " : " + ali.y);
            System.out.println("Hassan's location: " + hassan.x + " : " + hassan.y);
        }
        input.close();
    }
}


