package org.example;

public class Rover {

    public RoverPosition position;

    public Rover(int x, int y) {
        position = new RoverPosition(x,y);
    }

    public void receiveCommands(String commands) {
        switch (commands) {
            case "b" -> position.x -= 1;
            case "f" -> position.x += 1;
            case "l" -> position.y -= 1;
            case "r" -> position.y += 1;
        }
    }
}