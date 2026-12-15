package it.unicam.cs.followme.model.shape;

import it.unicam.cs.followme.model.Coordinates;

/**
 * Le classi che implementano questa interfaccia sono delle figure con centro, label e dimensioni.
 * @param <C> coordinata.
 */
public interface ShapeInterface<C extends Coordinates>{

    /**
     * Questo metodo determina se una coordinata è nell'area della figura.
     * @param coord coordinata.
     * @return vero o falso.
     */
    boolean inShape(C coord);

    /**
     *
     * @return le dimensioni della figura.
     */
    double[] getDimensions();
}
