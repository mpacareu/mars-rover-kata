package org.example;

import javax.crypto.CipherInputStream;

/**
 * RoverMovementFoward
 */
public class RoverMovementForward implements RoverMovement {

  @Override
  public void move(RoverPosition currentPosition) {
    char currentDirection = currentPosition.getDirection();

    if (currentDirection == 'N') {
      currentPosition.y += 1;
      return;
    }

    if (currentDirection == 'E') {
      currentPosition.x += 1;
      return;
    }

    if (currentDirection == 'S') {
      currentPosition.y -= 1;
      return;
    }

    if (currentDirection == 'W') {
      currentPosition.x -= 1;
    }
  }
}
