package it.unicam.cs.followme.model.instruction;

import it.unicam.cs.followme.model.Coordinates;
import it.unicam.cs.followme.model.Environment;
import it.unicam.cs.followme.model.Robot;
import it.unicam.cs.followme.model.program.ExecutorVisitor;

/**
 * Rappresenta un RepeatCommand.
 */
public class RepeatCommand implements Command<Robot, Coordinates> {

    private int repetitions;
    private final int initialRepetitions;

    public RepeatCommand(int repetitions) {
        this.repetitions = 0;
        this.initialRepetitions = repetitions;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public int getInitialRepetitions() {
        return initialRepetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }

    @Override
    public Command<Robot, Coordinates> clone() {
        return new RepeatCommand(this.initialRepetitions);
    }

    @Override
    public boolean execute(ExecutorVisitor<Robot, Coordinates> e, Environment<Robot, Coordinates> env, Robot r) {
        return e.execute(this, env, r);
    }


}
