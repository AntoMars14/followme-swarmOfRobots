package it.unicam.cs.followme.io;

import it.unicam.cs.followme.model.Coordinates;
import it.unicam.cs.followme.model.Environment;
import it.unicam.cs.followme.model.Robot;
import it.unicam.cs.followme.utilities.FollowMeParserException;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;


import static org.junit.jupiter.api.Assertions.*;

class PlaneLoaderTest {

    private PlaneLoader pl = new PlaneLoader();
    private Environment<Robot, Coordinates> e;

    @Test
    void setEnvRobots() throws FollowMeParserException, IOException {

        e = pl.setEnvRobots(new File("src/test/resources/programtest.txt"));
        assertEquals(e.getEntityCoordinates().size(), 30);

    }

    @Test
    void setEnvShapes() throws FollowMeParserException, IOException {
        e = pl.setEnvShapes(new File("src/test/resources/shapestest.txt"));
        assertEquals(e.getShapes().size(), 2);
    }
}