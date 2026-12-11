package org.example;

import static org.example.Direction.*;
public class TurnRightStrategy implements MovementStrategy {
    @Override
    public void move(Rover rover) {
        switch (rover.getDirection()) {
            case N -> rover.setDirection(E);
            case E -> rover.setDirection(S);
            case S -> rover.setDirection(W);
            case W -> rover.setDirection(N);
        }
    }
}
