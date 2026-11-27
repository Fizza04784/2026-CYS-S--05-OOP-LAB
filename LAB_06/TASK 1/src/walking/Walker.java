
package walking;

public class Walker {
    private int x;
    private int y;

    public Walker() {
        x = 0;
        y = 0;
    }

    public void move(String direction) {
        switch (direction) {
            case "v":
                y--;
                break;
            case "^":
                y++;
                break;
            case ">":
                x++;
                break;
            case "<":
                x--;
                break;
        }
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public String toString() {
        return x + " : " + y;
    }
}

