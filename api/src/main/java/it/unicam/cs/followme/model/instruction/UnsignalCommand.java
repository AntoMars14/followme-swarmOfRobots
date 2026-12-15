package it.unicam.cs.followme.model.instruction;

import it.unicam.cs.followme.model.Coordinates;
import it.unicam.cs.followme.model.Environment;
import it.unicam.cs.followme.model.Robot;
import it.unicam.cs.followme.model.program.ExecutorVisitor;

/**
 * Rappresenta un UnsignalCommand.
 */
public class UnsignalCommand implements Command<Robot, Coordinates>{

    private final String label;

    public UnsignalCommand(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public Command<Robot, Coordinates> clone() {
        return new UnsignalCommand(getLabel());
    }

    @Override
    public boolean execute(ExecutorVisitor<Robot, Coordinates> e, Environment<Robot, Coordinates> env, Robot r) {
        return e.execute(this, env, r);
    }

}
