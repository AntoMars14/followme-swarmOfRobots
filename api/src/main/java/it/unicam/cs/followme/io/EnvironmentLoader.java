package it.unicam.cs.followme.io;

import it.unicam.cs.followme.model.Coordinates;
import it.unicam.cs.followme.model.Entity;
import it.unicam.cs.followme.model.Environment;
import it.unicam.cs.followme.utilities.FollowMeParserException;

import java.io.File;
import java.io.IOException;

/**
 * Le classi che implementano questa interfaccia hanno il compito di creare l'ambiente a partire dal file del programma
 * dei robot e dal file delle figure dell'ambiente.
 * @param <E> entità.
 * @param <C> coordinaata.
 */
public interface EnvironmentLoader<E extends Entity, C extends Coordinates>{

    /**
     * Crea un ambiente dove vegono posizionati in modo random i robot con associato il programma otternuto dal parsing del file.
     * @param robotProgram file con il programma
     * @return l'ambiente.
     * @throws IOException
     * @throws FollowMeParserException
     */
    Environment<E, C> setEnvRobots(File robotProgram) throws IOException, FollowMeParserException;

    /**
     * Crea un ambiente dove vengono inserite le figure ottenute dal parsing del file che descrive le figure.
     * @param shapes file che descrive le figure.
     * @return l'ambiente.
     * @throws IOException
     * @throws FollowMeParserException
     */
    Environment<E, C> setEnvShapes(File shapes) throws IOException, FollowMeParserException;
}
