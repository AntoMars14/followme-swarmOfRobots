package it.unicam.cs.followme.model.program;

import it.unicam.cs.followme.model.Coordinates;
import it.unicam.cs.followme.model.Direction;
import it.unicam.cs.followme.model.Plane;
import it.unicam.cs.followme.model.Robot;
import it.unicam.cs.followme.model.instruction.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class ExecutorTest {

    private Robot r = new Robot(new Programm(new ArrayList<>()));
    private Executor e = new Executor();
    private Plane p = new Plane();

    @Test
    void testExecuteMove() {
        e.execute(new MoveCommand(1, 2, 3), p, r);
        Direction d = Direction.coordToDirection(new Coordinates(1, 2));
        assertEquals(r.getDir().getDirX(), d.getDirX());
        assertEquals(r.getDir().getDirY(), d.getDirY());
        assertEquals(r.getSpeed(), 3);
    }

    @Test
    void testExecuteContinue() {
        Direction d = new Direction(0.8, 0.6);
        r.setDir(d);
        r.setLabel("Test");
        r.setSpeed(5);
        ContinueCommand command = new ContinueCommand(2);
        e.execute(command, p, r);
        assertEquals(r.getDir().getDirX(), d.getDirX());
        assertEquals(r.getDir().getDirY(), d.getDirY());
        assertEquals(r.getLabel(), "Test");
        assertEquals(r.getSpeed(), 5);
        assertEquals(command.getS(), command.getInitialS()-1);
    }

    @Test
    void testExecuteMoveRandom() {
        e.execute(new MoveRandomCommand(100, 200, 100, 200, 5), p, r);
        Direction d = Direction.coordToDirection(new Coordinates(1, 2));
        assertEquals(r.getSpeed(), 5);
    }

    @Test
    void testExecuteSignal() {
        e.execute(new SignalCommand("Test1"), p, r);
        assertEquals(r.getLabel(), "Test1");
    }

    @Test
    void testExecuteUnsignal() {
        r.setLabel("Test2");
        e.execute(new UnsignalCommand("Test1"), p, r);
        assertEquals(r.getLabel(), "Test2");
        e.execute(new UnsignalCommand("Test2"), p, r);
        assertEquals(r.getLabel(), null);
    }

    @Test
    void testExecuteFollow() {
        r.setLabel("Test3");
        r.setDir(new Direction(0.8, 0.6));
        Robot r2 = new Robot(new Programm(new ArrayList<>()));
        e.execute(new FollowCommand(100,5,"Test3"), p, r2);
        assertEquals(5, r2.getSpeed());

    }

    @Test
    void testExecuteStop() {
        r.setDir(new Direction(10, 10));
        r.setSpeed(5);
        e.execute(new StopCommand(), p, r);
        assertEquals(0, r.getDir().getDirX());
        assertEquals(0, r.getDir().getDirY());
        assertEquals(0, r.getSpeed());
    }

    @Test
    void testExecuteDoForever() {
        Executor e2 = new Executor();
        e2.execute(new DoForeverCommand(), p, r);
        assertEquals(1, e2.getIndex());
    }

    @Test
    void testExecuteUntil() {
        Executor e2 = new Executor();
        e2.execute(new UntilCommand("Until"), p, r);
        assertEquals(1, e2.getIndex());
    }

    @Test
    void testExecuteRepeat() {
        Executor e2 = new Executor();
        e2.execute(new RepeatCommand(3), p, r);
        assertEquals(1, e2.getIndex());

    }

    @Test
    void testExecuteDone() {
        Executor e2 = new Executor();
        e2.execute(new RepeatCommand(3), p, r);
        e2.execute(new DoneCommand(), p, r);
        assertEquals(0, e2.getIndex());
    }
}