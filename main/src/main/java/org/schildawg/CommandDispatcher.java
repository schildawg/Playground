package org.schildawg;

import lombok.Setter;

import org.schildawg.game.GameState;
import org.schildawg.nlp.Sentence;
import org.schildawg.nlp.VerbRegistry;
import org.schildawg.utils.Console;

import java.util.Arrays;

/**
 * Command dispatcher.
 */
public final class CommandDispatcher {
    @Setter
    private VerbRegistry verbRegistry;

    private String it;

    public void dispatch(Sentence sentence, GameState state) {
        boolean handled;
        if ("it".equals(sentence.getDirectObject())) {
            sentence.setDirectObject(it);
        }
        else {
            it = sentence.getIndirectObject();
        }

        var indirectObject = state.findObject(getNoun(sentence.getIndirectObject()));
        handled = indirectObject.handle(sentence, state);
        if (handled) {
            return;
        }

        var directObject = state.findObject(getNoun(sentence.getDirectObject()));
        handled = directObject.handle(sentence, state);
        if (handled) {
            return;
        }

        var verb = verbRegistry.getHandler(sentence.getVerb().toLowerCase());
        if (verb != null) {
            verb.handle(sentence, state);
        }
        else {
            Console.writeLn("I don't know how to do that!");
        }
    }

    private String getNoun(String input) {
        if (input == null) {
            return null;
        }

        String[] parts = input.split(" ");
        String finalWord = parts[parts.length - 1];
        String[] beginningWords = Arrays.copyOfRange(parts, 0, parts.length - 1);
        return finalWord;
    }
}