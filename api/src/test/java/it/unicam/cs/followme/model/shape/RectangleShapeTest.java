package it.unicam.cs.followme.model.shape;

import it.unicam.cs.followme.model.Coordinates;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RectangleShapeTest {

    @Test
    void inShape() {
        Coordinates c = new Coordinates(40, 40);
        Coordinates c2 = new Coordinates(35, 9);
        RectangleShape r = new RectangleShape("Test", new Coordinates(50, 50), 20, 40);
        assertTrue(r.inShape(c));
        assertFalse(r.inShape(c2));
    }
}