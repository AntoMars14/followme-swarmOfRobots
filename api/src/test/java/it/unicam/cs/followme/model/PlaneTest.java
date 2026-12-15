package it.unicam.cs.followme.model;

import com.sun.source.tree.AssertTree;
import it.unicam.cs.followme.model.program.Programm;
import it.unicam.cs.followme.model.shape.CircleShape;
import it.unicam.cs.followme.model.shape.RectangleShape;
import it.unicam.cs.followme.model.shape.Shape;
import it.unicam.cs.followme.utilities.FollowMeParser;
import it.unicam.cs.followme.utilities.FollowMeParserException;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class PlaneTest {

    private Robot r1 = new Robot(new Programm(new ArrayList<>()));
    private Robot r2 = new Robot(new Programm(new ArrayList<>()));
    private Robot r3 = new Robot(new Programm(new ArrayList<>()));
    private Robot r4 = new Robot(new Programm(new ArrayList<>()));
    private Coordinates c1 = new Coordinates(10,20.3);
    private Coordinates c2 = new Coordinates(11,220.4);
    private Coordinates c3 = new Coordinates(100,202.3);
    private Coordinates c4 = new Coordinates(110,47.3);
    private Shape<Coordinates> c = new CircleShape("Ciaof", c1, 30);
    private Shape<Coordinates> r = new RectangleShape("Testf", c2, 30, 50);


    @Test
    void getPositionof() {
        Map<Robot, Coordinates> m = new HashMap<>();
        m.put(r1, c1);
        m.put(r2, c2);
        m.put(r3, c3);
        m.put(r4, c4);
        Plane p = new Plane();
        p.set(m);
        assertEquals(c1, p.getPositionof(r1));
        assertEquals(c2, p.getPositionof(r2));
        assertEquals(c3, p.getPositionof(r3));
        assertEquals(c4, p.getPositionof(r4));
    }

    @Test
    void getPositionsLabel() {
        Map<Robot, Coordinates> m = new HashMap<>();
        r1.setLabel("Ciao");
        r2.setLabel("Test");
        r3.setLabel("Prova");
        m.put(r1, c1);
        m.put(r2, c2);
        m.put(r3, c3);
        Plane p = new Plane();
        p.set(m);
        assertEquals(c1, p.getPositionsLabel("Ciao").get(0));
        assertEquals(c2, p.getPositionsLabel("Test").get(0));
        assertEquals(c3, p.getPositionsLabel("Prova").get(0));

    }

    @Test
    void getLabel() {
        Plane p = new Plane();
        p.addShape(c);
        p.addShape(r);
        assertEquals(c.getLabel(), p.getLabel(c1).get(0));
        assertEquals(r.getLabel(), p.getLabel(c2).get(0));

    }

    @Test
    void generateRobots() {
        Plane p = new Plane();
        p.generateRobots(10,new Programm(new ArrayList<>()));
        assertEquals(10, p.getEntityCoordinates().size());

    }

    @Test
    void addShape() {
        Plane p = new Plane();
        p.addShape(c);
        p.addShape(r);
        List<Shape<Coordinates>> s = new ArrayList<>();
        s.add(c);
        s.add(r);
        assertTrue(p.getShapes().containsAll(s));

    }

    @Test
    void swarmNext() throws FollowMeParserException, IOException {
        Handler h = new Handler();
        FollowMeParser f =new FollowMeParser(h);
        f.parseRobotProgram(Path.of("src/test/resources/programtest.txt"));
        Robot r = new Robot(h.getProgramm());
        Coordinates c = new Coordinates(0, 0);
        Robot r2 = new Robot(h.getProgramm());
        Coordinates c2 = new Coordinates(1, 1);
        Map<Robot, Coordinates> m = new HashMap<>();
        m.put(r, c);
        m.put(r2, c2);
        Plane p = new Plane();
        p.set(m);
        Map<Robot, Coordinates> newm = p.swarmNext();
        Coordinates c3 = new Coordinates(0.8, 0.6);
        Coordinates c4 = new Coordinates(1.8, 1.6);
        assertEquals(c3.getX(), newm.get(r).getX());
        assertEquals(c3.getY(), newm.get(r).getY());
        assertEquals(c4.getX(), newm.get(r2).getX());
        assertEquals(c4.getY(), newm.get(r2).getY());
    }

    @Test
    void set() {
        Map<Robot, Coordinates> m = new HashMap<>();
        m.put(r1, c1);
        m.put(r2, c2);
        m.put(r3, c3);
        Plane p = new Plane();
        p.set(m);
        assertEquals(c1, p.getPositionof(r1));
        assertEquals(c2, p.getPositionof(r2));
        assertEquals(c3, p.getPositionof(r3));
    }

    @Test
    void getEntityCoordinates() {
        Map<Robot, Coordinates> m = new HashMap<>();
        m.put(r1, c1);
        m.put(r2, c2);
        m.put(r3, c3);
        m.put(r4, c4);
        Plane p = new Plane();
        p.set(m);
        List<Coordinates> l = new ArrayList<>();
        l.add(c1);
        l.add(c2);
        l.add(c3);
        l.add(c4);
        assertTrue(p.getEntityCoordinates().containsAll(l));
    }

    @Test
    void isInLabel() {
        Plane p = new Plane();
        p.addShape(c);
        p.addShape(r);
        Map<Robot, Coordinates> m = new HashMap<>();
        m.put(r1, c1);
        m.put(r2, c2);
        p.set(m);
        assertTrue(p.isInLabel(c1, "Ciaof"));
        assertTrue(p.isInLabel(c2, "Testf"));

    }
}