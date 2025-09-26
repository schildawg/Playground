package org.schildawg.nlp.testdata;

import org.schildawg.game.GameState;
import org.schildawg.nlp.Handler;
import org.schildawg.nlp.Sentence;
import org.schildawg.nlp.Verb;

@Verb({"pick up", "run", "jump"})
public class VerbAnnotatedClass implements Handler {
    @Override
    public boolean handle(Sentence sentence, GameState state) {
        return true;
    }
}
