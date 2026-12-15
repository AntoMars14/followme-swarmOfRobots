package it.unicam.cs.followme.model.instruction;

import it.unicam.cs.followme.model.Coordinates;
import it.unicam.cs.followme.model.Environment;
import it.unicam.cs.followme.model.Robot;
import it.unicam.cs.followme.model.program.ExecutorVisitor;

/**
 * Rappresenta un FollowCommand.
 */
public class FollowCommand implements Command<Robot, Coordinates> {
    private final double dist;
    private final double speed;
    private final String label;


    public FollowCommand(double dist, double speed, String label) {
        this.dist = dist;
        this.speed = speed;
        this.label = label;
    }

    public double getDist() {
        return dist;
    }

    public double getSpeed() {
        return speed;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public Command<Robot, Coordinates> clone() {
        return new FollowCommand(getDist(), getSpeed(), getLabel());
    }

    @Override
    public boolean execute(ExecutorVisitor<Robot, Coordinates> e, Environment<Robot, Coordinates> env, Robot r) {
        return e.execute(this, env, r);
    }

}
