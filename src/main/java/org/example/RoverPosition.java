package org.example;

/**
 * RoverPosition
 */
public class RoverPosition {
  public Integer x = 0, y = 0;
  private char[] direction = new char[] { 'N', 'E', 'S', 'W' };
  private Integer directionIndex = 0;

  public char getDirection() {
    return direction[directionIndex];
  }
}
