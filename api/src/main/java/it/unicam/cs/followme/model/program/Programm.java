package it.unicam.cs.followme.model.program;

import it.unicam.cs.followme.model.Coordinates;
import it.unicam.cs.followme.model.Environment;
import it.unicam.cs.followme.model.Robot;
import it.unicam.cs.followme.model.instruction.Command;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Questa classe rappresenta un programma eseguibile.
 */
public class Programm implements ProgramInterface<Robot, Coordinates> {

    private List<Command<Robot, Coordinates>> commands;

    private final Executor e;

    /**
     * Costruisce un programma eseguibile.
     * @param commands lista di comandi.
     */
    public Programm(List<Command<Robot, Coordinates>> commands) {
        if(commands == null) throw new NullPointerException("Lista di comandi null non ammessa");
        this.commands = commandClone(commands);//la lista di comandi viene clonata per garantire l'information hiding
        this.e = new Executor();
    }


    @Override
    public Programm clone() {
        //List<Command<Robot, Coordinates>> newc = this.commands.stream().map(c -> c.clone()).collect(Collectors.toList());
        //return new Programm(newc);
        return new Programm(commandClone(this.commands));
    }

    @Override
    public void nextStep(Environment<Robot, Coordinates> env, Robot r){
        while(hasNext() && !this.commands.get(e.getIndex()).execute(e, env, r)){}/*fin quando c'è un comando successivo e fin
        quando i comandi eseguiti sono comandi che verificano le condizioni dei cicli(quindi non modificano lo stato del robot)
        si esegue il comando successivo*/
    }

    @Override
    public boolean hasNext(){
        if(e.getIndex()<commands.size()) return true;
        return false;
    }

    /**
     * Clona una lista di comandi, ottenendone una nuova e indippendente.
     * @param com liasta di comandi.
     * @return nuova lista di comandi clonata.
     */
    private List<Command<Robot, Coordinates>> commandClone(List<Command<Robot, Coordinates>> com) {
        return com.stream().map(c -> c.clone()).collect(Collectors.toList());
    }


}
