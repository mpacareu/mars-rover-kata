package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RoverTest {

    @Test
    public void testReceiveCommands() {
    }

    @Test
    public void startsAtGivenPositionAndDirection() {
        Rover rover = new Rover(0, 0, 'N');

        assertEquals(0, rover.getX());
        assertEquals(0, rover.getY());
        assertEquals('N', rover.getDirection());
    }

    @Test
    public void movesForwardFacingNorth() {
        Rover rover = new Rover(0, 0, 'N');

        rover.receiveCommands("f");

        assertEquals(0, rover.getX());
        assertEquals(1, rover.getY());
    }
}
