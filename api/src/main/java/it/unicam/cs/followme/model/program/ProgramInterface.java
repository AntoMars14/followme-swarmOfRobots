package it.unicam.cs.followme.model.program;

import it.unicam.cs.followme.model.Coordinates;
import it.unicam.cs.followme.model.Entity;
import it.unicam.cs.followme.model.Environment;

/**
 * Le classi che implementano questa interfaccia rappresentano un programma eseguibile.
 * @param <E> entità.
 * @param <C> posizione.
 */
public interface ProgramInterface<E extends Entity, C extends Coordinates>{

     /**
      * Clona un programma, restituendo un nuovo programma identico al precedente e indipendente dal precedente.
      * @return il programma clonato.
      */
     Programm clone();

     /**
      * Esegue un comando sull'entità.
      * @param env l'ambiente attuale.
      * @param e l'entità.
      */
     void nextStep(Environment<E, C> env, E e);

     /**
      *
      * @return true se c'è un altro comando da eseguire nel programma, false altrimenti.
      */
     boolean hasNext();

}
