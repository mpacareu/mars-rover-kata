package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RoverTest {
  RoverMovementProvider provider = new RoverMovementProvider();
  RoverPosition position = new RoverPosition();

  @BeforeEach
  public void testReceiveCommands() {
    position = new RoverPosition();
  }

  @Test
  public void testMoveRoverForward() {
    String command = "forward";

    RoverMovement movement = provider.gRoverMovement(command);
    movement.move(position);

    assertEquals(1, position.y);
  }

  @Test
  public void testMoveRoverBackwards() {
    String command = "backward";

    RoverMovement movement = provider.gRoverMovement(command);
    movement.move(position);

    assertEquals(-1, position.y);
  }
}
