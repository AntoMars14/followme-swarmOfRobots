package it.unicam.cs.followme.model;

import static java.lang.Math.sqrt;

/**
 * Questa classe rappresenta una direzione(versore) nello spazio bidimensionale.
 */
public class Direction {

    double dirX;
    double dirY;

    /**
     * Costruisce una nuova direzione.
     * @param dirX componente x della direzione
     * @param dirY componente t della direzione
     */
    public Direction(double dirX, double dirY) {
        this.dirX = dirX;
        this.dirY = dirY;
    }

    /**
     *
     * @return la componente x della direzione
     */
    public double getDirX() {
        return dirX;
    }

    /**
     *
     * @return la componente y della direzione
     */
    public double getDirY() {
        return dirY;
    }

    /**
     * A partire da una coordinata qualsiasi si ottiene la direzione associata, cioè viene normalizzato il vettore.
     * @param c coordinata
     * @return la direzione
     */
    public static Direction coordToDirection(Coordinates c){
        double v = sqrt(Math.pow(c.getX(), 2) + Math.pow(c.getY(), 2));
        return new Direction(c.getX()/v, c.getY()/v);
    }
}
