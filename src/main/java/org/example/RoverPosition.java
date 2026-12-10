package org.example;

public class RoverPosition {
    public int x;
    public int y;
    public int directionNorth;
    public int directionSouth;
    public int directionEast;
    public int directionWest;

    public RoverPosition(int x, int y) {
        this.x = x;
        this.y = y;
        this.directionNorth = 0;
        this.directionSouth = 0;
        this.directionEast = 0;
        this.directionWest = 0;
    }
}
