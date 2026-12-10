package org.example;

/**
 * RoverMovementProvider
 */
public class RoverMovementProvider {

  RoverMovement gRoverMovement(String command) {
    if (command == "forward") {
      return new RoverMovementForward();
    }

    // TODO: add all RoverMovement
    //
    // if (command == "backward"){
    return new RoverMovementBackward();
    // }
  }

}
