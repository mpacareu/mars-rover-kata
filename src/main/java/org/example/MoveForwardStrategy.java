package org.example;

public class MoveForwardStrategy extends AbstractMovementStrategy {

    @Override
    int getNewX(Rover rover) {
        return switch (rover.getDirection()) {
            case N, S -> rover.getX();
            case E -> rover.getX() + 1;
            case W -> rover.getX() - 1;

        };
    }

    @Override
    int getNewY(Rover rover) {
        return switch (rover.getDirection()) {
            case E, W -> rover.getY();
            case N -> rover.getY() + 1;
            case S -> rover.getY() - 1;
        };

    }
}
