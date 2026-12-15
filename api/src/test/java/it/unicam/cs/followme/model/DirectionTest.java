package it.unicam.cs.followme.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DirectionTest {

    @Test
    void coordToDirection() {
        Direction d1 = Direction.coordToDirection(new Coordinates(10, 10));
        Direction d2 = Direction.coordToDirection(new Coordinates(20, 20));
        assertEquals(d1.getDirX(), d2.getDirX());
        assertEquals(d1.getDirY(), d2.getDirY());
    }
}