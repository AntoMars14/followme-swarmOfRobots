package it.unicam.cs.followme.model.program;

import it.unicam.cs.followme.model.Coordinates;
import it.unicam.cs.followme.model.Direction;
import it.unicam.cs.followme.model.Environment;
import it.unicam.cs.followme.model.Robot;
import it.unicam.cs.followme.model.instruction.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import static java.lang.Math.sqrt;

/**
 * Questa classe rappresenta un esecutore(visitor) per i comandi.
 */
public class Executor implements ExecutorVisitor<Robot, Coordinates> {

    private int index;
    private Stack<Integer> loopIndex;
    private int lastDoneindex;

    /**
     * Costruisce un Executor.
     */
    public Executor() {
        this.index = 0;
        this.loopIndex = new Stack<>();
        this.lastDoneindex = -1;
    }

    @Override
    public boolean execute(MoveCommand c, Environment<Robot, Coordinates> env, Robot robot) {
        robot.setDir(Direction.coordToDirection(new Coordinates(c.getDirX(), c.getDirY())));
        robot.setSpeed(c.getSpeed());
        index++;
        return true;
    }

    @Override
    public boolean execute(ContinueCommand c, Environment<Robot, Coordinates> env, Robot robot) {
        if(c.getS() < c.getInitialS())
            c.setS(c.getS() + 1);
        else
            index++;
        return true;
    }

    @Override
    public boolean execute(MoveRandomCommand c, Environment<Robot, Coordinates> env, Robot robot) {
        robot.setDir(Direction.coordToDirection(Coordinates.randomCoord(c.getX1(), c.getX2(), c.getY1(), c.getY2())));
        robot.setSpeed(c.getSpeed());
        index++;
        return true;
    }

    @Override
    public boolean execute(SignalCommand c, Environment<Robot, Coordinates> env, Robot robot) {
        robot.setLabel(c.getLabel());
        index++;
        return true;
    }

    @Override
    public boolean execute(UnsignalCommand c, Environment<Robot, Coordinates> env, Robot robot) {
        if(c.getLabel().equals(robot.getLabel()))
            robot.setLabel(null);
        index++;
        return true;
    }

    @Override
    public boolean execute(FollowCommand c, Environment<Robot, Coordinates> env, Robot robot) {
        List<Coordinates> coords = env.getPositionsLabel(c.getLabel());
        List<Coordinates> eliminate = new ArrayList<>();
        for (Coordinates coord: coords) {
            if(distance(env.getPositionof(robot), coord) > c.getDist())
                eliminate.add(coord);
        }
        coords.removeAll(eliminate);
        if(coords.isEmpty()) robot.setDir(Direction.coordToDirection(Coordinates.randomCoord(-c.getDist(), c.getDist(),-c.getDist(), c.getDist())));
        else robot.setDir(Direction.coordToDirection(average(coords)));
        robot.setSpeed(c.getSpeed());
        index++;
        return true;
    }

    @Override
    public boolean execute(StopCommand c, Environment<Robot, Coordinates> env, Robot robot) {
        robot.setSpeed(0);
        robot.setDir(new Direction(0, 0));
        index++;
        return true;
    }

    @Override
    public boolean execute(DoForeverCommand c, Environment<Robot, Coordinates> env, Robot robot) {
        loopIndex.push(index);
        index++;
        return false;
    }

    @Override
    public boolean execute(UntilCommand c, Environment<Robot, Coordinates> env, Robot robot) {
        if(!env.isInLabel(env.getPositionof(robot), c.getLabel()) || !(lastDoneindex>index)){
            loopIndex.push(index);
            index++;
        } else{
            index = lastDoneindex + 1;
        }
        return false;
    }

    @Override
    public boolean execute(RepeatCommand c, Environment<Robot, Coordinates> env, Robot robot) {
        if(c.getRepetitions() == c.getInitialRepetitions()){
            index = lastDoneindex + 1;
            c.setRepetitions(0);
        } else{
            c.setRepetitions(c.getRepetitions()+1);
            loopIndex.push(index);
            index++;
        }
        return false;

    }

    @Override
    public boolean execute(DoneCommand c, Environment<Robot, Coordinates> env, Robot robot) {
        lastDoneindex = index;
        index = loopIndex.pop();
        return false;

    }

    private double distance(Coordinates c1, Coordinates c2){
        return sqrt(Math.pow((c1.getX() - c2.getX()), 2) + Math.pow((c1.getY() - c2.getY()), 2));
    }

    private Coordinates average(List<Coordinates> coords){
        double x = 0;
        double y = 0;
        for (Coordinates c : coords) {
            x += c.getX();
            y += c.getY();
        }
        return new Coordinates(x/coords.size(), y/ coords.size());
    }

    public int getIndex() {
        return index;
    }
}
