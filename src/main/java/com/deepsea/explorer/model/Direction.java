package com.deepsea.explorer.model;

public enum Direction {
    NORTH, EAST, SOUTH, WEST;

    public Direction turnLeft() {
        return values()[(ordinal() + 3) % 4]; // Rotate counterclockwise
    }

    public Direction turnRight() {
        return values()[(ordinal() + 1) % 4]; // Rotate clockwise
    }
}
