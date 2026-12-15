package it.unicam.cs.followme.model;

import it.unicam.cs.followme.model.program.Programm;
import it.unicam.cs.followme.model.shape.Shape;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Questa classe rappresenta un ambiente bidimensionale dove si trovano figure e robot ai quali sono associate le loro posizioni.
 */
public class Plane implements Environment<Robot, Coordinates>{


    private Map<Robot, Coordinates> robots;
    private List<Shape<Coordinates>> shapes;

    /**
     * Si ottiene un Plane vuoto.
     */
    public Plane() {
        this.robots = new HashMap<>();
        this.shapes = new ArrayList<>();
    }


    @Override
    public Coordinates getPositionof(Robot robot) {
        return robots.get(robot);
    }

    @Override
    public List<Coordinates> getPositionsLabel(String label) {
        return this.robots.keySet().stream().filter(r -> label.equals(r.getLabel())).map(r -> this.getPositionof(r)).collect(Collectors.toList());
    }


    @Override
    public List<String> getLabel(Coordinates coord) {
        return shapes.stream().filter(s -> s.inShape(coord)).map(s -> s.getLabel()).collect(Collectors.toList());
    }

    @Override
    public void generateRobots(int n, Programm p) {
        this.robots =
                IntStream.range(0,n)
                        .boxed()
                        .collect(Collectors.toMap(i -> new Robot(p.clone()),
                                i -> Coordinates.randomCoord(-400,800, -300,550)));
    }

    @Override
    public void addShape(Shape<Coordinates> s) {
        this.shapes.add(s);
    }

    @Override
    public Map<Robot, Coordinates> swarmNext() {
        this.robots.keySet().stream().filter(r -> !r.getProgramm().hasNext()).forEach(r -> r.setSpeed(0));
        this.robots.keySet().stream().filter(r -> r.getProgramm().hasNext())
                .forEach(robot -> robot.getProgramm().nextStep(this, robot));
        return this.robots.keySet().stream()
                .collect(Collectors.toMap(r -> r,
                        r -> new Coordinates(this.getPositionof(r).getX() + r.getDir().getDirX()*r.getSpeed(),
                                this.getPositionof(r).getY() + r.getDir().getDirY()*r.getSpeed())));
    }

    @Override
    public Environment<Robot, Coordinates> set(Map<Robot, Coordinates> updates) {
        this.robots = updates;
        return this;
    }

    @Override
    public List<Coordinates> getEntityCoordinates() {
        return this.robots.values().stream().toList();
    }

    @Override
    public List<Robot> getEntities() {
        return this.robots.keySet().stream().toList();
    }

    @Override
    public List<Shape<Coordinates>> getShapes() {
        return this.shapes;
    }


    @Override
    public boolean isInLabel(Coordinates c, String label) {
        return this.shapes.stream().filter(s -> s.getLabel().equals(label)).map(s -> s.inShape(c)).anyMatch(Boolean.TRUE::equals);
    }


}
