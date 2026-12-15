package it.unicam.cs.followme.model;

import it.unicam.cs.followme.model.program.Programm;

/**
 * Le classi che implementano questa interfaccia rappresentano un entità con direzione, velocità, label e programma eseguibile
 * associato.
 */
public interface Entity{

   Direction getDir();
   String getLabel();
   double getSpeed();
   Programm getProgramm();
}
