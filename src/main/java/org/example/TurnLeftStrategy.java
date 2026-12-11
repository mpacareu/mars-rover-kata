package org.example;

import static org.example.Direction.*;
public class TurnLeftStrategy implements MovementStrategy {
    @Override
    public void move(Rover rover) {
        switch (rover.getDirection()) {
            case N -> rover.setDirection(W);
            case W -> rover.setDirection(S);
            case S -> rover.setDirection(E);
            case E -> rover.setDirection(N);
        }
    }
}
