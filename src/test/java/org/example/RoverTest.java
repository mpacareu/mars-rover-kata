package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class RoverTest {

    Planet mars = new Planet();

    @Test
    public void givenForwardCommandFacingNorth_thenRoverMovesForward() {
        FakePlanet fakeMars = new FakePlanet();
        fakeMars.setFakeValue(true);
        Rover rover = new Rover(fakeMars, Direction.N, 0, 0);
        rover.receiveCommands("f");
        assertEquals(0, rover.getX());
        assertEquals(1, rover.getY());
    }

    @Test
    public void givenBackwardsCommandFacingNorth_thenRoverMovesBackward() {
        FakePlanet fakeMars = new FakePlanet();
        fakeMars.setFakeValue(true);
        Rover rover = new Rover(fakeMars, Direction.N, 0, 1);
        rover.receiveCommands("b");
        assertEquals(0, rover.getX());
        assertEquals(0, rover.getY());
    }

    @Test
    void givenTurnLeftCommandFacingNorth_thenRoverTurnsLeft() {
        FakePlanet fakeMars = new FakePlanet();
        fakeMars.setFakeValue(true);
        Rover rover = new Rover(fakeMars, Direction.N, 0, 0);
        rover.receiveCommands("l");
        assertEquals(Direction.W, rover.getDirection());
    }

    @Test
    void givenTurnRightCommandFacingNorth_thenRoverTurnsRight() {
        FakePlanet fakeMars = new FakePlanet();
        fakeMars.setFakeValue(true);
        Rover rover = new Rover(fakeMars, Direction.N, 0, 0);
        rover.receiveCommands("r");
        assertEquals(Direction.E, rover.getDirection());
    }

    @Test
    void givenMultipleCommands_thenRoverMovesAccordingly() {
        FakePlanet fakeMars = new FakePlanet();
        fakeMars.setFakeValue(true);
        Rover rover = new Rover(fakeMars, Direction.N, 0, 0);
        rover.receiveCommands("f,f,r,f,f,l,b,b");
        assertEquals(2, rover.getX());
        assertEquals(0, rover.getY());
        assertEquals(Direction.N, rover.getDirection());
    }

    @Test
    void givenMultipleCommandsWithInvalidPosition_thenRoverDoesNotMove() {

        FakePlanet fakeMars = new FakePlanet();
        fakeMars.setFakeValue(false);
        Rover rover = new Rover(fakeMars, Direction.N, 0, 2);
        rover.receiveCommands("f");
        assertEquals(0, rover.getX());
        assertEquals(2, rover.getY());
        assertEquals(Direction.N, rover.getDirection());
    }

    @Test
    void testPlanetIsSpherical_implementedAsAGrid() {
        FakePlanet fakeMars = new FakePlanet();
        fakeMars.setFakeValue(true);
        Rover rover = new Rover(fakeMars, Direction.N, 0, 0);
        rover.receiveCommands("b,l,f");
        assertEquals(9, rover.getY());
        assertEquals(9, rover.getX());
        assertEquals(Direction.W, rover.getDirection());
    }
}
