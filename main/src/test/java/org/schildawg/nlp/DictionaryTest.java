package org.schildawg.nlp;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class DictionaryTest {

    @Test
    void testRegisterWord() {
        var dictionary = new Dictionary();
        dictionary.registerWord("run", PartOfSpeech.VERB);
        dictionary.registerWord("run", PartOfSpeech.NOUN);

        var partsOfSpeech = dictionary.getPartsOfSpeech("run");
        assertTrue(partsOfSpeech.contains(PartOfSpeech.VERB));
        assertTrue(partsOfSpeech.contains(PartOfSpeech.NOUN));
    }

    @Test
    void testGetPartsOfSpeech() {
        var dictionary = new Dictionary();
        dictionary.registerWord("quickly", PartOfSpeech.ADVERB);

        var partsOfSpeech = dictionary.getPartsOfSpeech("quickly");
        assertEquals(1, partsOfSpeech.size());
        assertTrue(partsOfSpeech.contains(PartOfSpeech.ADVERB));
    }

    @Test
    void testGetPartsOfSpeechForUnregisteredWord() {
        var dictionary = new Dictionary();

        var partsOfSpeech = dictionary.getPartsOfSpeech("unknown");
        assertTrue(partsOfSpeech.isEmpty());
    }

    @Test
    void testIsTypeOfSpeech() {
        var dictionary = new Dictionary();
        dictionary.registerWord("run", PartOfSpeech.VERB);

        assertTrue(dictionary.isTypeOfSpeech("run", PartOfSpeech.VERB));
        assertFalse(dictionary.isTypeOfSpeech("run", PartOfSpeech.NOUN));
    }

    @Test
    void testCaseInsensitiveRegistration() {
        var dictionary = new Dictionary();
        dictionary.registerWord("Run", PartOfSpeech.VERB);

        assertTrue(dictionary.isTypeOfSpeech("run", PartOfSpeech.VERB));
        assertTrue(dictionary.isTypeOfSpeech("RUN", PartOfSpeech.VERB));
    }

    @Test
    void testRegisterMultiWordVerb() {
        var dictionary = new Dictionary();
        dictionary.registerWord("pick up", PartOfSpeech.VERB);

        var partsOfSpeech = dictionary.getPartsOfSpeech("pick up");
        assertTrue(partsOfSpeech.contains(PartOfSpeech.VERB));
        assertEquals(1, partsOfSpeech.size());
    }
}