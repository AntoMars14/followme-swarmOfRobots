package it.unicam.cs.followme.model;

import it.unicam.cs.followme.model.program.Programm;

/**
 * Questa classe rappresenta un robot.
 */
public class Robot implements Entity{
    private String label;
    private Direction dir;
    private double speed;

    private Programm p;

    /**
     * Costruisce un robot.
     * @param p programma associato al robot.
     */
    public Robot(Programm p) {
        if(p == null) throw new NullPointerException("Programa null non ammesso");
        this.label = "";
        this.dir = new Direction(0, 0);
        this.p = p;
    }

    /**
     * @return la label che il robot segnala robot.
     */
    @Override
    public String getLabel() {
        return label;
    }

    /**
     * Imposta la label che il robot deve segnalare.
     * @param label da impostare
     */
    public void setLabel(String label) {
        this.label = label;
    }

    /**
     * Imposta la nuova direzione del robot.
     * @param dir direzione da impostare.
     */
    public void setDir(Direction dir) {
        this.dir = dir;
    }

    /**
     * Imposta la nuova velocità al robot.
     * @param speed velocità da impostare.
     */
    public void setSpeed(double speed) {
        this.speed = speed;
    }

    /**
     *
     * @return la direzione del robot.
     */
    @Override
    public Direction getDir() {
        return dir;
    }

    /**
     *
     * @return la velocità del robot.
     */
    @Override
    public double getSpeed() {
        return speed;
    }

    /**
     *
     * @return il programma associato al robot.
     */
    @Override
    public Programm getProgramm() {
        return this.p;
    }
}
