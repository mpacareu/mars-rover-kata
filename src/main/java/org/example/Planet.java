package org.example;

import java.util.Random;
import java.util.random.RandomGenerator;
public class Planet {

    public final int MAX_WIDTH = 10;
    public final int MAX_HEIGHT = 10;

    public boolean isValidPosition(RoverPosition position) {
        return Random.from(RandomGenerator.getDefault()).nextBoolean();
    }

    public RoverPosition getPosition(int x, int y) {
        return new RoverPosition(normalizeX(x), normalizeY(y));
    }

    private int normalizeX(int x) {
        return (x + MAX_WIDTH) % MAX_WIDTH;
    }

    private int normalizeY(int y) {
        return (y + MAX_HEIGHT) % MAX_HEIGHT;
    }
}
