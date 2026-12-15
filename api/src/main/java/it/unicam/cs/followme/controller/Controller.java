package it.unicam.cs.followme.controller;

import it.unicam.cs.followme.model.*;
import it.unicam.cs.followme.model.shape.Shape;
import it.unicam.cs.followme.io.EnvironmentLoader;
import it.unicam.cs.followme.io.PlaneLoader;
import it.unicam.cs.followme.utilities.FollowMeParserException;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.function.Supplier;

/**
 * Classe che rappresenta il controller di un'esecuzione di questa applicazione.
 * @param <E> entità.
 * @param <C> coordinata.
 */
public class Controller<E extends Entity, C extends Coordinates>{

    private Environment<E, C> field;

    private final EnvironmentLoader<E, C> pl;

    private final Supplier<Environment<E, C>> envBuilder;

    /**
     *
     * @return un controller.
     */
    public static Controller<Robot, Coordinates> getRobotsController(){
        return new Controller<>(new PlaneLoader(), Plane::new);
    }

    /**
     *Crea un controller a partire da un EnviromentLoader e un Supplier dell'Environment.
     * @param pl environementLoader
     * @param envbuilder Supplier
     */
    public Controller(EnvironmentLoader<E, C> pl, Supplier<Environment<E, C>> envbuilder) {
        this.pl = pl;
        this.envBuilder = envbuilder;
        this.field = envBuilder.get();
    }

    /**
     * Carica l'ambiente ottenuto generando i robot con associato il programma ottenuto con il parsing.
     * @param programFile file contenente il programma.
     * @throws FollowMeParserException
     * @throws IOException
     */
    public void createRobots(File programFile) throws FollowMeParserException, IOException {
        field = pl.setEnvRobots(programFile);

    }

    /**
     * Carica l'ambiente ottenuto aggiungendo le figure ottenute dal parsing del file delle figure.
     * @param shapesFile file delle figure.
     * @throws FollowMeParserException
     * @throws IOException
     */
    public void createShapes(File shapesFile) throws FollowMeParserException, IOException {
        field = pl.setEnvShapes(shapesFile);

    }

    /**
     *Effettua un'evoluzione dell'ambiente(ambiente dopo l'esecuzione di 1 comando per ogni robot).
     */
    public void forwardStep(){
        field = field.nextEnv();
    }

    /**
     * @param robot un robot.
     * @return la posizione del robot nell'ambiente.
     */
    public C getCoordinates(E robot){
        return this.field.getPositionof(robot);
    }

    /**
     *
     * @return la lista dei robot presenti nell'ambiente
     */
    public List<E> getRobots(){
        return this.field.getEntities();
    }

    /**
     *
     * @return la lista delle figure nell'ambiente.
     */
    public List<Shape<C>> getShapes() {
        return this.field.getShapes();
    }

    /**
     * Ambiente vuoto senza robot e figure.
     */
    public void clear(){
        this.field = envBuilder.get();
    }




}
