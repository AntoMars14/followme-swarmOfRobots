package it.unicam.cs.followme.model.instruction;

import it.unicam.cs.followme.model.Coordinates;
import it.unicam.cs.followme.model.Environment;
import it.unicam.cs.followme.model.Robot;
import it.unicam.cs.followme.model.program.ExecutorVisitor;

/**
 * Rappresenta un MoveRandomCommand.
 */
public class MoveRandomCommand implements Command<Robot, Coordinates> {

    private final double x1;
    private final double x2;
    private final double y1;
    private final double y2;
    private final double speed;

    public MoveRandomCommand(double x1, double x2, double y1, double y2, double speed) {
        this.x1 = x1;
        this.x2 = x2;
        this.y1 = y1;
        this.y2 = y2;
        this.speed = speed;
    }

    public double getX1() {
        return x1;
    }

    public double getX2() {
        return x2;
    }

    public double getY1() {
        return y1;
    }

    public double getY2() {
        return y2;
    }

    public double getSpeed() {
        return speed;
    }

    @Override
    public Command<Robot, Coordinates> clone() {
        return new MoveRandomCommand(getX1(), getX2(), getY1(), getY2(), getSpeed());
    }

    @Override
    public boolean execute(ExecutorVisitor<Robot, Coordinates> e, Environment<Robot, Coordinates> env, Robot r) {
        return e.execute(this, env, r);
    }

}
