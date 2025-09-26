package org.schildawg.world;

import org.schildawg.game.GameState;
import org.schildawg.nlp.Handler;
import org.schildawg.nlp.Sentence;
import org.schildawg.nlp.Verb;
import org.schildawg.utils.Console;

@Verb({"look", "examine"})
public class LookVerb implements Handler {
    @Override
    public boolean handle(Sentence sentence, GameState state) {
        if (sentence.getDirectObject() == null) {
            Console.writeLn("Look at what?");
            return true;
        }

        Console.writeLn("I don't see anything special about that.");
        return true;
    }
}
