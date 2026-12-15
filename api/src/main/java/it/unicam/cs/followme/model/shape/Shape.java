package it.unicam.cs.followme.model.shape;

import it.unicam.cs.followme.model.Coordinates;

/**
 * Classe astratta che rappresenta una figura con centro e label.
 * @param <C> coordinata.
 */
public abstract class Shape<C extends Coordinates> implements ShapeInterface<C>{
    private final String label;
    private final C center;

    /**
     * Costruisce una figura con label e centro.
     * @param label una label.
     * @param center un centro(coordinata).
     */
    public Shape(String label, C center) {
        if(label == null) throw new NullPointerException("Label null non ammessa");
        if(center == null) throw new NullPointerException("centro null non ammesso");
        this.label = label;
        this.center = center;
    }

    /**
     *
     * @return la label della figura.
     */
    public String getLabel() {
        return label;
    }

    /**
     *
     * @return il centro della figura.
     */
    public C getCenter() {
        return center;
    }

}
