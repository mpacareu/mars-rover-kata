package org.example;

public class Rover {

    public RoverPosition position;

    public Rover(int x, int y) {
        position = new RoverPosition(x,y);
    }

    public void receiveCommands(String commands) {
        position.x += 1;
    }
}