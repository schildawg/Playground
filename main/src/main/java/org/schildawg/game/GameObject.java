package org.schildawg.game;

import lombok.Getter;
import org.schildawg.ServiceRegistry;
import org.schildawg.nlp.*;

import java.util.Arrays;

@Noun(name = "object")
public class GameObject implements Handler {
    @Getter
    protected String description;

    public GameObject(String description) {
        this.description = description;
    }

    public boolean matches(String noun, String[] adjectives) {
        var annotation = this.getClass().getAnnotation(Noun.class);
        if (annotation == null) {
            return false;  // No @Noun annotation present
        }

        // Compare noun
        if (!annotation.name().equalsIgnoreCase(noun)) {
            return false;
        }

        // Compare adjectives
        return Arrays.stream(adjectives).allMatch(adj -> Arrays.stream(annotation.adjectives()).anyMatch(adj::equalsIgnoreCase));
    }

    protected String getVerb(String word) {
        var registry = ServiceRegistry.getInstance().getService(VerbRegistry.class);
        if (registry == null) {
            return word;
        }

        var handler = registry.getHandler(word);
        Verb verbAnnotation = handler.getClass().getAnnotation(Verb.class);
        if (verbAnnotation != null && verbAnnotation.value().length > 0) {
            return verbAnnotation.value()[0];
        }
        return word;
    }

    @Override
    public boolean handle(Sentence sentence, GameState state) {
        return false;
    }
}