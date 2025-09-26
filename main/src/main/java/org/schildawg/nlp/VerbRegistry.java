package org.schildawg.nlp;

import java.util.*;

/**
 * A registry to manage verbs and their associated handler classes.
 */
public class VerbRegistry {
    private final Map<String, Handler> verbToHandler = new HashMap<>();

    /**
     * Registers a verb and associates it with a handler class.
     * @param verb the verb to register.
     * @param handlerClass the class of the handler to associate with the verb.
     */
    public void registerVerb(String verb, Class<? extends Handler> handlerClass) {
        try {
            // Create an instance of the handler class
            var handlerInstance = handlerClass.getDeclaredConstructor().newInstance();
            verbToHandler.put(verb.toLowerCase(), handlerInstance);
        }
        catch (ReflectiveOperationException e) {
            throw new RuntimeException("Failed to instantiate handler class: " + handlerClass.getName(), e);
        }
    }

    /**
     * Retrieves the handler associated with a verb.
     * @param verb the verb to look up.
     * @return the handler associated with the verb, or null if none exist.
     */
    public Handler getHandler(String verb) {
        return verbToHandler.get(verb.toLowerCase());
    }

    /**
     * Checks if a verb is registered.
     * @param verb the verb to check.
     * @return true if the verb is registered, false otherwise.
     */
    public boolean isRegistered(String verb) {
        return verbToHandler.containsKey(verb.toLowerCase());
    }
}