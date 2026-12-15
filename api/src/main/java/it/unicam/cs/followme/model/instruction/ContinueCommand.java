package it.unicam.cs.followme.model.instruction;

import it.unicam.cs.followme.model.Coordinates;
import it.unicam.cs.followme.model.Environment;
import it.unicam.cs.followme.model.Robot;
import it.unicam.cs.followme.model.program.ExecutorVisitor;

/**
 * Rappresenta un ContinueCommand.
 */
public class ContinueCommand implements Command<Robot, Coordinates>{

    private int s;
    private final int initialS;

    public ContinueCommand(int s) {
        this.s = 0;
        this.initialS = s;
    }

    public int getS() {
        return s;
    }

    public int getInitialS() {
        return initialS;
    }

    public void setS(int s) {
        this.s = s;
    }

    @Override
    public Command<Robot, Coordinates> clone() {
        return new ContinueCommand(initialS);
    }

    @Override
    public boolean execute(ExecutorVisitor<Robot, Coordinates> e, Environment<Robot, Coordinates> env, Robot r) {
        return e.execute(this, env, r);
    }

}
