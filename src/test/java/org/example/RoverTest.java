package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class RoverTest {

    @Test
    public void testReceiveCommands() {
        RoverPosition destinedPosition =
                new RoverPosition(2,1);
        RoverPosition roverPosition = new RoverPosition(1, 1);
        Rover rover = new Rover(1,1);
        rover.receiveCommands("f");
        assertEquals(destinedPosition.x, rover.position.x);
    }

    @Test
    public void testReceiveForwardCommand() {
        RoverPosition destinedPosition =
                new RoverPosition(2,1);
        RoverPosition roverPosition = new RoverPosition(1, 1);
        Rover rover = new Rover(1,1);
        rover.receiveCommands("f");
        assertEquals(destinedPosition.x, rover.position.x);
    }

    @Test
    public void testReceiveBackwardCommand() {
        RoverPosition destinedPosition =
                new RoverPosition(0,1);
        RoverPosition roverPosition = new RoverPosition(1, 1);
        Rover rover = new Rover(1,1);
        rover.receiveCommands("b");
        assertEquals(destinedPosition.x, rover.position.x);
    }
}
