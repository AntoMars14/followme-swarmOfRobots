package it.unicam.cs.followme.model.instruction;

import it.unicam.cs.followme.model.Coordinates;
import it.unicam.cs.followme.model.Environment;
import it.unicam.cs.followme.model.Robot;
import it.unicam.cs.followme.model.program.ExecutorVisitor;

/**
 * Rappresenta un MoveCommand.
 */
public class MoveCommand implements Command<Robot, Coordinates> {

    private final double dirX;
    private final double dirY;
    private final double speed;

    public MoveCommand(double dirX, double dirY, double speed) {
        this.dirX = dirX;
        this.dirY = dirY;
        this.speed = speed;
    }

    public double getDirX() {
        return dirX;
    }

    public double getDirY() {
        return dirY;
    }

    public double getSpeed() {
        return speed;
    }



    @Override
    public Command<Robot, Coordinates> clone() {
        return new MoveCommand(this.dirX, this.dirY, this.speed);
    }

    @Override
    public boolean execute(ExecutorVisitor<Robot, Coordinates> e, Environment<Robot, Coordinates> env, Robot r){
        return e.execute(this, env, r);
    }

}
