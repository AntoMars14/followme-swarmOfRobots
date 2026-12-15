package it.unicam.cs.followme.io;

import it.unicam.cs.followme.model.*;
import it.unicam.cs.followme.model.program.Programm;
import it.unicam.cs.followme.model.shape.CircleShape;
import it.unicam.cs.followme.model.shape.RectangleShape;
import it.unicam.cs.followme.utilities.FollowMeParser;
import it.unicam.cs.followme.utilities.FollowMeParserException;
import it.unicam.cs.followme.utilities.ShapeData;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * Questa classe genera un Plane a partire dal file che contiene il programma e dal file che coontiene la descrizione
 * delle figure.
 */
public class PlaneLoader implements EnvironmentLoader<Robot, Coordinates>{

    private final FollowMeParser parser;
    private final Handler handler;
    private Environment<Robot, Coordinates> field;

    /**
     * Costruisce un PlaneLoader.
     */
    public PlaneLoader() {
        this.handler = new Handler();
        this.parser = new FollowMeParser(this.handler);
        this.field = new Plane();
    }

    @Override
    public Environment<Robot, Coordinates> setEnvRobots(File robotProgram) throws IOException, FollowMeParserException {
        parser.parseRobotProgram(robotProgram);
        Programm p = handler.getProgramm();
        randomRobots(p);
        return field;
    }

    @Override
    public Environment<Robot, Coordinates> setEnvShapes(File shapes) throws IOException, FollowMeParserException {

        List<ShapeData> s = parser.parseEnvironment(shapes);
        shape(s);
        return field;

    }

    /**
     * Genera i robot con associato il programma.
     * @param p il programma.
     */
    private void randomRobots(Programm p){
            field.generateRobots(30, p);
    }

    /**
     * Aggiunge le figure all'ambiente.
     * @param s lista delle figure da aggiungere.
     */
    private void shape(List<ShapeData> s) {
        for (ShapeData sd : s) {
            if (sd.shape().equals("CIRCLE"))
             field.addShape(new CircleShape(sd.label(), new Coordinates(sd.args()[0], sd.args()[1]), sd.args()[2]));
            else if (sd.shape().equals("RECTANGLE"))
                field.addShape(new RectangleShape(sd.label(), new Coordinates(sd.args()[0], sd.args()[1]), sd.args()[2], sd.args()[3]));
        }
    }


}
