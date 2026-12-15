package it.unicam.cs.followme.model.instruction;

import it.unicam.cs.followme.model.Coordinates;
import it.unicam.cs.followme.model.Entity;
import it.unicam.cs.followme.model.Environment;
import it.unicam.cs.followme.model.program.ExecutorVisitor;

/**
 * Le classi che implementano questa interfaccia sono dei comandi eseguibili su un'entità.
 * @param <E> entità.
 * @param <C> posizione nello spazio.
 */
public interface Command<E extends Entity, C extends Coordinates>{

    /**
     * Questo metodo permette di clonare un comando, cioè di ottenerne una copia identica indipendente.
     * @return il comando clonato.
     */
    Command<E, C> clone();

    /**
     * Rappresenta l'esecuzione del comando sull'entità fornita come parametro, dipendentemente dallo stato attuale dell'ambiente
     * e l'esecuzione è possibile grazie all'ExecutorVisitor che permette l'esecuzione di qualsiasi tipo di comando(visitor
     * pattern)
     * @param e l'ExecutorVisitor
     * @param env l'ambiente attuale
     * @param r l'entità sulla quale eseguire il comando
     * @return true se è stato eseguito un comando sull'entità, false se è stato eseguito un comando che verifica una condizione
     * di un loop.
     */
    boolean execute(ExecutorVisitor<E, C> e, Environment<E, C> env, E r);
}
