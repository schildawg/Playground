package org.schildawg.nlp;

import lombok.Getter;
import lombok.Setter;

/**
 * Represents a sentence with its components.
 */
@Getter
@Setter
public class Sentence {
    private String verb;
    private String directObject;
    private String indirectObject;
    private String preposition;

    /**
     * Constructor.
     * @param verb the verb of the sentence.
     * @param directObject the direct object of the sentence.
     * @param indirectObject the indirect object of the sentence.
     * @param preposition the preposition of the sentence.
     */
    public Sentence(String verb, String directObject, String indirectObject, String preposition) {
        this.verb = verb;
        this.directObject = directObject;
        this.indirectObject = indirectObject;
        this.preposition = preposition;
    }

    @Override
    public String toString() {
        return "Sentence{verb='" + verb + "', directObject='" + directObject + "', indirectObject='" + indirectObject + "', preposition='" + preposition + "'}";
    }
}