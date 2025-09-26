package org.schildawg.world;

import org.schildawg.game.GameState;
import org.schildawg.nlp.Handler;
import org.schildawg.nlp.Sentence;
import org.schildawg.nlp.Verb;
import org.schildawg.utils.Console;

@Verb({"run"})
public class RunVerb implements Handler {
    @Override
    public boolean handle(Sentence sentence, GameState state) {
        Console.writeLn("Run what?");

        return true;
    }
}
