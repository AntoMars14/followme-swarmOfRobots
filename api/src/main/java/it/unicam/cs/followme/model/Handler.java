package it.unicam.cs.followme.model;

import it.unicam.cs.followme.model.instruction.*;
import it.unicam.cs.followme.model.program.Programm;
import it.unicam.cs.followme.utilities.FollowMeParserHandler;

import java.util.ArrayList;
import java.util.List;

/**
 *Questa classe rappresenta il gestore del parsing del file del programma, che permette di ottenere un programma eseguibile
 * alla fine del parsing.
 */
public class Handler implements FollowMeParserHandler {

    private boolean parsed;

    private List<Command<Robot, Coordinates>> c;

    /**
     * Costruisce un handler.
     */
    public Handler() {
    }

    @Override
    public void parsingStarted() {
        c = new ArrayList<>();
        parsed = false;
    }

    @Override
    public void parsingDone() {
        parsed = true;
    }

    @Override
    public void moveCommand(double[] args) {
        c.add(new MoveCommand(args[0], args[1], args[2]));
    }

    @Override
    public void moveRandomCommand(double[] args) {
        c.add(new MoveRandomCommand(args[0], args[1], args[2], args[3], args[4]));
    }

    @Override
    public void signalCommand(String label) {
        c.add(new SignalCommand(label));
    }

    @Override
    public void unsignalCommand(String label) {
        c.add(new UnsignalCommand(label));
    }

    @Override
    public void followCommand(String label, double[] args) {
        c.add(new FollowCommand(args[0], args[1], label));
    }

    @Override
    public void stopCommand() {
        c.add(new StopCommand());
    }

    @Override
    public void continueCommand(int s) {
        c.add(new ContinueCommand(s));
    }

    @Override
    public void repeatCommandStart(int n) {
        c.add(new RepeatCommand(n));
    }

    @Override
    public void untilCommandStart(String label) {
        c.add(new UntilCommand(label));
    }

    @Override
    public void doForeverStart() {
        c.add(new DoForeverCommand());
    }

    @Override
    public void doneCommand() {
        c.add(new DoneCommand());
    }

    public boolean isParsed() {
        return parsed;
    }

    /**
     *
     * @return il programma eseguibile ottenuto dopo il parsing del file.
     */
    public Programm getProgramm() {
        return new Programm(c);
    }
}
