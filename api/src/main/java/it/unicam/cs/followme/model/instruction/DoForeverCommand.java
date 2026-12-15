package it.unicam.cs.followme.model.instruction;

import it.unicam.cs.followme.model.Coordinates;
import it.unicam.cs.followme.model.Environment;
import it.unicam.cs.followme.model.Robot;
import it.unicam.cs.followme.model.program.ExecutorVisitor;

/**
 * Rappresenta un DoForeverCommand.
 */
public class DoForeverCommand implements Command<Robot, Coordinates> {


    public DoForeverCommand() {}

    @Override
    public Command<Robot, Coordinates> clone() {
        return new DoForeverCommand();
    }

    @Override
    public boolean execute(ExecutorVisitor<Robot, Coordinates> e, Environment<Robot, Coordinates> env, Robot r) {
        return e.execute(this, env, r);
    }

}
