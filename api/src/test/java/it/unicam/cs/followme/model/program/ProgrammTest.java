package it.unicam.cs.followme.model.program;

import it.unicam.cs.followme.model.Coordinates;
import it.unicam.cs.followme.model.Plane;
import it.unicam.cs.followme.model.Robot;
import it.unicam.cs.followme.model.instruction.Command;
import it.unicam.cs.followme.model.instruction.MoveCommand;
import it.unicam.cs.followme.utilities.RobotCommand;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProgrammTest {

    @Test
    void testClone() {
        List<Command<Robot, Coordinates>> l = new ArrayList<>();
        l.add(new MoveCommand(0.4, 0.3, 1));
        Programm p =new Programm(l);
        Programm p2 = p.clone();
        assertNotEquals(p, p2);//i programmi non hanno lo stesso riferimento
        Robot r = new Robot(p);
        Robot r2 = new Robot(p2);
        Plane pl = new Plane();
        p.nextStep(pl, r);
        p2.nextStep(pl, r2);
        assertEquals(r.getDir().getDirX(), r2.getDir().getDirX());//i programmi producono lo stesso risultato
        assertEquals(r.getDir().getDirY(), r2.getDir().getDirY());
        assertEquals(r.getSpeed(), r2.getSpeed());

    }

    @Test
    void nextStep() {
        List<Command<Robot, Coordinates>> l = new ArrayList<>();
        l.add(new MoveCommand(0.4, 0.3, 3));
        Programm p =new Programm(l);
        Robot r = new Robot(p);
        Plane pl = new Plane();
        p.nextStep(pl, r);
        assertEquals(r.getDir().getDirX(), 0.8);//il nextStep su r produce il risultato atteso
        assertEquals(r.getDir().getDirY(), 0.6);
        assertEquals(r.getSpeed(), 3);
    }

    @Test
    void hasNext() {
        List<Command<Robot, Coordinates>> l = new ArrayList<>();
        l.add(new MoveCommand(0.4, 0.3, 3));
        Programm p =new Programm(l);
        Robot r = new Robot(p);
        Plane pl = new Plane();
        assertTrue(p.hasNext());
        p.nextStep(pl, r);
        assertFalse(p.hasNext());
    }
}