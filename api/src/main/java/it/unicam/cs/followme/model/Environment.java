package it.unicam.cs.followme.model;

import it.unicam.cs.followme.model.program.Programm;
import it.unicam.cs.followme.model.shape.Shape;

import java.util.List;
import java.util.Map;

/**
 * Le classi che implementato questa interfaccia rappresentano un ambiente dove ci sono figure e entità alle quali viene
 * associata la loro posizione.
 * @param <E> entità.
 * @param <C> posizione.
 */
public interface Environment<E extends Entity, C extends Coordinates>{

    /**
     * Dota un'entità restituisce la sua posizione.
     * @param entity un robot.
     * @return la posizione del robot.
     */
    C getPositionof(E entity);

    /**
     * Data una label restituisce le posizioni delle entità che segnalano quella label.
     * @param label una label.
     * @return lista con le posizioni dei robot.
     */
    List<C> getPositionsLabel(String label);

    /**
     * Ritorna la lista delle label delle figure presenti in una data posizione.
     * @param coord una posizione.
     * @return la lista delle label delle figure.
     */
    List<String> getLabel(C coord);

    /**
     * Genera n entità(robot) dato un programma e associa loro una posizione random.
     * @param n numero di robot da generare.
     * @param p programma da associare ai robot.
     */
    void generateRobots(int n, Programm p);

    /**
     *
     * @return il nuovo ambiente dopo l'applicazione di un comando ad ogni robot.
     */
    default Environment<E, C> nextEnv(){return set(swarmNext());}

    /**
     * Aggiunge una figura all'ambiente.
     * @param s figura da aggiungere.
     */
    void addShape(Shape<C> s);

    /**
     * Applica il comando successivo del programma ad ogni entità e calcola le nuove posizione delle entità.
     * @return una map con le entità e le nuove posizioni associate ad essi.
     */
    Map<E, C> swarmNext();

    /**
     * Ritorna un nuovo ambiente a partire da una map di entità e relative posizioni fornita come parametro.
     * @param updates map di entità e relative posizioni associate.
     * @return il nuovo ambiente.
     */
    Environment<E, C> set(Map<E, C> updates);

    /**
     *
     * @return lista di tutte le posizioni delle entità.
     */
    List<C> getEntityCoordinates();

    /**
     *
     * @return lista di tutte le entità.
     */
    List<E> getEntities();

    /**
     *
     * @return lista di tutte le figure presenti.
     */
    List<Shape<C>> getShapes();

    /**
     * Determina se una coordinata si trova in una figura che ha come label la label fornita come parametro.
     * @param c una coordinata.
     * @param label una label.
     * @return vero o falso.
     */
    boolean isInLabel(C c, String label);

}
