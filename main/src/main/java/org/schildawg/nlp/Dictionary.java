package org.schildawg.nlp;

import java.util.*;

/**
 * A dictionary to register words and their associated parts of speech.
 */
public class Dictionary {
    private final Map<String, Set<PartOfSpeech>> wordToPartsOfSpeech = new HashMap<>();

    /**
     * Registers a word to a specific part of speech.
     * @param word the word to register.
     * @param partOfSpeech the part of speech to associate with the word.
     */
    public void registerWord(String word, PartOfSpeech partOfSpeech) {
        wordToPartsOfSpeech
            .computeIfAbsent(word.toLowerCase(), k -> new HashSet<>())
            .add(partOfSpeech);
    }

    /**
     * Retrieves the parts of speech associated with a word.
     * @param word the word to look up.
     * @return a set of parts of speech associated with the word, or an empty set if none exist.
     */
    public Set<PartOfSpeech> getPartsOfSpeech(String word) {
        return wordToPartsOfSpeech.getOrDefault(word.toLowerCase(), Collections.emptySet());
    }

    /**
     * Checks if a word is associated with a specific part of speech.
     * @param word the word to check.
     * @param partOfSpeech the part of speech to verify.
     * @return true if the word is associated with the part of speech, false otherwise.
     */
    public boolean isTypeOfSpeech(String word, PartOfSpeech partOfSpeech) {
        return getPartsOfSpeech(word).contains(partOfSpeech);
    }
}