package org.example;

public class Rover {

    private final int x;
    private int y;
    private final char direction;

    public Rover(int x, int y, char direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
    }

    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }

    public char getDirection() {
        return direction;
    }

    public void receiveCommands(String commands) {
        if (commands == null || commands.isEmpty()) {
            return;
        }
        for (char command : commands.toCharArray()) {
            if (command == 'f') {
                y++;
            } else if (command == 'b') {
                y--;
            }
        }
    }
}
