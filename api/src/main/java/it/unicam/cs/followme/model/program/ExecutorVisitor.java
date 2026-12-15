package it.unicam.cs.followme.model.program;

import it.unicam.cs.followme.model.Coordinates;
import it.unicam.cs.followme.model.Entity;
import it.unicam.cs.followme.model.Environment;
import it.unicam.cs.followme.model.instruction.*;

/**
 * Le classi che implementano questa interfaccia rappresentano il visitor(visitor pattern) e permettono l'esecuzione
 * dei comandi.
 * @param <E> entità.
 * @param <C> coordinata.
 */
public interface ExecutorVisitor<E extends Entity, C extends Coordinates> {

    /**
     * Rappresenta l'esecuzione di un MoveCommand.
     * @param c il comando.
     * @param env l'ambiente.
     * @param e l'entità.
     * @return true se è stato eseguito un comando che ha modificato lo stato dell'entità, false e è stato eseguito un
     * comando per la verfica delle conzioni di un ciclo.
     */
    public boolean execute(MoveCommand c, Environment<E, C> env, E e);

    /**
     * Rappresenta l'esecuzione di un ContinueCommand.
     * @param c il comando.
     * @param env l'ambiente.
     * @param e l'entità.
     * @return true se è stato eseguito un comando che ha modificato lo stato dell'entità, false e è stato eseguito un
     * comando per la verfica delle conzioni di un ciclo.
     */
    public boolean execute(ContinueCommand c, Environment<E, C> env, E e);

    /**
     * Rappresenta l'esecuzione di un MoveRandomCommand.
     * @param c il comando.
     * @param env l'ambiente.
     * @param e l'entità.
     * @return true se è stato eseguito un comando che ha modificato lo stato dell'entità, false e è stato eseguito un
     * comando per la verfica delle conzioni di un ciclo.
     */
    public boolean execute(MoveRandomCommand c, Environment<E, C> env, E e);

    /**
     * Rappresenta l'esecuzione di un SignalCommand.
     * @param c il comando.
     * @param env l'ambiente.
     * @param e l'entità.
     * @return true se è stato eseguito un comando che ha modificato lo stato dell'entità, false e è stato eseguito un
     * comando per la verfica delle conzioni di un ciclo.
     */
    public boolean execute(SignalCommand c, Environment<E, C> env, E e);

    /**
     * Rappresenta l'esecuzione di un UnsignalCommand.
     * @param c il comando.
     * @param env l'ambiente.
     * @param e l'entità.
     * @return true se è stato eseguito un comando che ha modificato lo stato dell'entità, false e è stato eseguito un
     * comando per la verfica delle conzioni di un ciclo.
     */
    public boolean execute(UnsignalCommand c, Environment<E, C> env, E e);

    /**
     * Rappresenta l'esecuzione di un FollowCommand.
     * @param c il comando.
     * @param env l'ambiente.
     * @param e l'entità.
     * @return true se è stato eseguito un comando che ha modificato lo stato dell'entità, false e è stato eseguito un
     * comando per la verfica delle conzioni di un ciclo.
     */
    public boolean execute(FollowCommand c, Environment<E, C> env, E e);

    /**
     * Rappresenta l'esecuzione di uno StopCommand.
     * @param c il comando.
     * @param env l'ambiente.
     * @param e l'entità.
     * @return true se è stato eseguito un comando che ha modificato lo stato dell'entità, false e è stato eseguito un
     * comando per la verfica delle conzioni di un ciclo.
     */
    public boolean execute(StopCommand c, Environment<E, C> env, E e);

    /**
     * Rappresenta l'esecuzione di un DoForeverCommand.
     * @param c il comando.
     * @param env l'ambiente.
     * @param e l'entità.
     * @return true se è stato eseguito un comando che ha modificato lo stato dell'entità, false e è stato eseguito un
     * comando per la verfica delle conzioni di un ciclo.
     */
    public boolean execute(DoForeverCommand c, Environment<E, C> env, E e);

    /**
     * Rappresenta l'esecuzione di un UntilCommand.
     * @param c il comando.
     * @param env l'ambiente.
     * @param e l'entità.
     * @return true se è stato eseguito un comando che ha modificato lo stato dell'entità, false e è stato eseguito un
     * comando per la verfica delle conzioni di un ciclo.
     */
    public boolean execute(UntilCommand c, Environment<E, C> env, E e);

    /**
     * Rappresenta l'esecuzione di un RepeatCommand.
     * @param c il comando.
     * @param env l'ambiente.
     * @param e l'entità.
     * @return true se è stato eseguito un comando che ha modificato lo stato dell'entità, false e è stato eseguito un
     * comando per la verfica delle conzioni di un ciclo.
     */
    public boolean execute(RepeatCommand c, Environment<E, C> env, E e);

    /**
     * Rappresenta l'esecuzione di un DoneCommand.
     * @param c il comando.
     * @param env l'ambiente.
     * @param e l'entità.
     * @return true se è stato eseguito un comando che ha modificato lo stato dell'entità, false e è stato eseguito un
     * comando per la verfica delle conzioni di un ciclo.
     */
    public boolean execute(DoneCommand c, Environment<E, C> env, E e);

}
