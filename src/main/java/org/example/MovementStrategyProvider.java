package org.example;

public class MovementStrategyProvider {
    public static MovementStrategy get(String command) {
        return switch (command.toUpperCase()){
            case "L" -> new TurnLeftStrategy();
            case "R" -> new TurnRightStrategy();
            case "F" -> new MoveForwardStrategy();
            case "B" -> new MoveBackwardStrategy();
            default -> throw new IllegalArgumentException("Invalid command: " + command);
        };
    }
}
