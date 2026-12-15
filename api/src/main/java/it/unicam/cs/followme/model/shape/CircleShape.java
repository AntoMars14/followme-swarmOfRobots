package it.unicam.cs.followme.model.shape;

import it.unicam.cs.followme.model.Coordinates;

import static java.lang.Math.sqrt;

/**
 * Classe che rappresenta la figura cerchio.
 */
public class CircleShape extends Shape<Coordinates>{
    private final double r;

    /**
     * Costruisce un cerchio.
     * @param label una label.
     * @param center il centro.
     * @param r il raggio.
     */
    public CircleShape(String label, Coordinates center, double r) {
        super(label, center);
        this.r = r;
    }

    @Override
    public boolean inShape(Coordinates coord) {
        double distance = sqrt(Math.pow((this.getCenter().getX()-coord.getX()), 2) +
                Math.pow((this.getCenter().getY()- coord.getY()),2));
        if(distance <= r) return true;
        return false;
    }

    @Override
    public double[] getDimensions() {
        return new double[]{this.r};
    }
}
