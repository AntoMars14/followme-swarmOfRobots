package it.unicam.cs.followme.model;

import java.util.Random;

/**
 * Questa classe rappresenta una coordinata nello spazio bidimensionale.
 */
public class Coordinates {
    private double x;
    private double y;

    /**
     * Si ottiene una coordinata.
     * @param x componente x della coordinata.
     * @param y componente y della coordinata.
     */
    public Coordinates(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     *
     * @return la componente x della coordinata.
     */
    public double getX() {
        return x;
    }

    /**
     *
     * @return la componenete y della coordinata.
     */
    public double getY() {
        return y;
    }

    /**
     *
     * @param x1 double.
     * @param x2 double.
     * @param y1 double.
     * @param y2 double.
     * @return una coordinata random con componente x tra x1 e x2 e coponente y tra y1 e y2.
     */
    public static Coordinates randomCoord(double x1, double x2, double y1, double y2){
        return new Coordinates(randomRange(x1, x2), randomRange(y1, y2));
    }

    /**
     *
     * @param x double.
     * @param y double.
     * @return un valore random tra x e y.
     */
    private static double randomRange(double x, double y){
        Random r = new Random();
        return (r.nextDouble() * (x-y)) + y;
    }
}
