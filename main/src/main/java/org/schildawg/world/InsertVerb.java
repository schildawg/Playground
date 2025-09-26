package org.schildawg.world;

import org.schildawg.game.GameState;
import org.schildawg.nlp.Handler;
import org.schildawg.nlp.Sentence;
import org.schildawg.nlp.Verb;
import org.schildawg.utils.Console;

@Verb({"insert", "put"})
public class InsertVerb implements Handler {
    @Override
    public boolean handle(Sentence sentence, GameState state) {
        Console.writeLn("I can't insert that.");

        return true;
    }
}
