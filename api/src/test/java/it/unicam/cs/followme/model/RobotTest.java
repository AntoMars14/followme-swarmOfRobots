package it.unicam.cs.followme.model;

import it.unicam.cs.followme.model.program.Programm;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class RobotTest {

    @Test
    void setLabel() {
        Robot r = new Robot(new Programm(new ArrayList<>()));
        r.setLabel("test");
        assertEquals(r.getLabel(), "test");
    }

}