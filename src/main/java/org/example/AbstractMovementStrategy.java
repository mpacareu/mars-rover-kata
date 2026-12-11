package org.example;

public abstract class AbstractMovementStrategy implements MovementStrategy {

    @Override
    public void move(Rover rover) {

        RoverPosition newPosition = rover.getPlanetPosition(getNewX(rover), getNewY(rover));
        if (rover.isValidPosition(newPosition)) {
            rover.setPosition(newPosition);
        }
    }

    abstract int getNewX(Rover rover);
    abstract int getNewY(Rover rover);
}
