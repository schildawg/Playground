package org.schildawg.nlp;

import org.schildawg.game.GameState;

/**
 * A public interface for handling sentences.
 */
public interface Handler {
    /**
     * Handles a given sentence.
     *
     * @param sentence The sentence to handle.
     */
    boolean handle(Sentence sentence, GameState state);
}