package it.unicam.cs.followme.model.shape;

import it.unicam.cs.followme.model.Coordinates;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CircleShapeTest {

    @Test
    void inShape() {
        Coordinates c = new Coordinates(1, 1);
        Coordinates c2 = new Coordinates(-10, -10);
        CircleShape circle = new CircleShape("Test", new Coordinates(5, 5), 10);
        assertTrue(circle.inShape(c));
        assertFalse(circle.inShape(c2));
    }
}