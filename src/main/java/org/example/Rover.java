package org.example;

import java.util.Arrays;

public class Rover {

    private RoverPosition position;
    private Direction direction;
    private final Planet planet;

    public Rover(Planet planet, Direction direction, int x, int y) {
        this.position = planet.getPosition(x, y);
        this.direction = direction;
        this.planet = planet;
    }

    public void receiveCommands(String commands) {
        Arrays.stream(commands.split(",")).forEach(command -> {
            MovementStrategy strategy = MovementStrategyProvider.get(command);
            strategy.move(this);
        });
    }

    public RoverPosition getPosition() {
        return position;
    }

    public int getY() {
        return getPosition().getY();
    }

    public int getX() {
        return getPosition().getX();
    }

    public void setPosition(RoverPosition position) {
        this.position = position;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public boolean isValidPosition(RoverPosition position) {
        return planet.isValidPosition(position);
    }

    public RoverPosition getPlanetPosition(int x, int y) {
        return planet.getPosition(x, y);
    }
}
