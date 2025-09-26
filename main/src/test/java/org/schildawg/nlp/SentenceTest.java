package org.schildawg.nlp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SentenceTest {

    @Test
    void testConstructorAndGetters() {
        var sentence = new Sentence("run", "race", "athlete", "towards");

        assertEquals("run", sentence.getVerb());
        assertEquals("race", sentence.getDirectObject());
        assertEquals("athlete", sentence.getIndirectObject());
        assertEquals("towards", sentence.getPreposition());
    }

    @Test
    void testSetters() {
        var sentence = new Sentence("run", "race", "athlete", "towards");

        sentence.setVerb("jump");
        sentence.setDirectObject("hurdle");
        sentence.setIndirectObject("runner");
        sentence.setPreposition("over");

        assertEquals("jump", sentence.getVerb());
        assertEquals("hurdle", sentence.getDirectObject());
        assertEquals("runner", sentence.getIndirectObject());
        assertEquals("over", sentence.getPreposition());
    }

    @Test
    void testToString() {
        var sentence = new Sentence("run", "race", "athlete", "towards");

        var expected = "Sentence{verb='run', directObject='race', indirectObject='athlete', preposition='towards'}";
        assertEquals(expected, sentence.toString());
    }
}