
package walking;

import java.util.Random;

public class RandomWalker extends Walker {

    private Random random = new Random();

    public void walk() {
        int direction = random.nextInt(4);

        switch (direction) {
            case 0:
                move("v");
                break;
            case 1:
                move("^");
                break;
            case 2:
                move(">");
                break;
            case 3:
                move("<");
                break;
        }
    }
}

