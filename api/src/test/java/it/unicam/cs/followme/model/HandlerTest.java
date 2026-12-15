package it.unicam.cs.followme.model;

import it.unicam.cs.followme.model.instruction.MoveCommand;
import it.unicam.cs.followme.model.program.Programm;
import it.unicam.cs.followme.utilities.FollowMeParser;
import it.unicam.cs.followme.utilities.FollowMeParserException;
import org.junit.jupiter.api.Test;

import javax.swing.*;
import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class HandlerTest {

    @Test
    void getProgramm() throws FollowMeParserException, IOException {
        Handler h = new Handler();
        FollowMeParser f =new FollowMeParser(h);
        f.parseRobotProgram(Path.of("src/test/resources/programtest.txt"));
        Robot r = new Robot(h.getProgramm());//creo un robot che ha come programma il programma ottenuto dall'handler
        Coordinates c = new Coordinates(0, 0);
        Map<Robot, Coordinates> m = new HashMap<>();
        m.put(r, c);
        Plane p = new Plane();
        p.set(m);
        p.nextEnv();//applico il primo comando del programma e verifico che generi i risultati attesi
        Coordinates c2 = new Coordinates(0.8, 0.6);
        assertEquals(c2.getX(), p.getPositionof(r).getX());
        assertEquals(c2.getY(), p.getPositionof(r).getY());
    }
}