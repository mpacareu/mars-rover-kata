package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RoverTest {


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

    @ParameterizedTest
    @NullAndEmptySource
    public void doesNotMoveWithoutCommands(String commands) {
        Rover rover = new Rover(0, 0, 'N');

        rover.receiveCommands(commands);

        assertEquals(0, rover.getX());
        assertEquals(0, rover.getY());
    }

    @Test
    public void executesMultipleCommands() {
        Rover rover = new Rover(0, 0, 'N');

        rover.receiveCommands("ff");

        assertEquals(0, rover.getX());
        assertEquals(2, rover.getY());
    }

    @Test
    public void movesBackwardFacingNorth() {
        Rover rover = new Rover(5, 5, 'N');

        rover.receiveCommands("b");

        assertEquals(5, rover.getX());
        assertEquals(4, rover.getY());
    }

    @ParameterizedTest
    @CsvSource({"N, 5, 6", "E, 6, 5", "S, 5, 4", "W, 4, 5"})
    public void movesForwardInEachDirection(char direction, int expectedX, int expectedY) {
        Rover rover = new Rover(5, 5, direction);

        rover.receiveCommands("f");

        assertEquals(expectedX, rover.getX());
        assertEquals(expectedY, rover.getY());
    }

    @ParameterizedTest
    @CsvSource({"N, 5, 4", "E, 4, 5", "S, 5, 6", "W, 6, 5"})
    public void movesBackwardInEachDirection(char direction, int expectedX, int expectedY) {
        Rover rover = new Rover(5, 5, direction);

        rover.receiveCommands("b");

        assertEquals(expectedX, rover.getX());
        assertEquals(expectedY, rover.getY());
    }
}
