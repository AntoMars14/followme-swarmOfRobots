package it.unicam.cs.followme.model.shape;

import it.unicam.cs.followme.model.Coordinates;

/**
 * Classe che rappresenta la figura rettangolo.
 */
public class RectangleShape extends Shape<Coordinates>{

    private final double w;
    private final double h;


    /**
     * Costruisce un rettangolo.
     * @param label una label.
     * @param center il centro.
     * @param w la larghezza.
     * @param h l'altezza.
     */
    public RectangleShape(String label, Coordinates center, double w, double h) {
        super(label, center);
        this.w = w;
        this.h = h;
    }

    @Override
    public boolean inShape(Coordinates coord) {
        if((coord.getX() <= this.getCenter().getX()+w/2 && coord.getX() >= this.getCenter().getX()-w/2) &&
                (coord.getY() <= this.getCenter().getY()+h/2 && coord.getY() >= this.getCenter().getY()-h/2))
            return true;
        return false;
    }

    @Override
    public double[] getDimensions() {
        return new double[]{this.w, this.h};
    }
}
