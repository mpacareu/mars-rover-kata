package org.example;

public class Rover {

    public RoverPosition position;

    public Rover(int x, int y) {
        position = new RoverPosition(x,y);
    }

    public void receiveCommands(String commands) {
        if(commands.equals("b")) {
            position.x -= 1;
        }
        else if(commands.equals("f")) {
            position.x += 1;
        }
        else if(commands.equals("l")) {
            position.y -= 1;
        }
    }
}