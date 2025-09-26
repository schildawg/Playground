package org.schildawg.nlp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SentenceParserTest {

    @Test
    void testParseSentence() {
        var dictionary = new Dictionary();
        dictionary.registerWord("the", PartOfSpeech.ARTICLE);
        dictionary.registerWord("open", PartOfSpeech.VERB);
        dictionary.registerWord("rusty", PartOfSpeech.ADJECTIVE);
        dictionary.registerWord("gate", PartOfSpeech.NOUN);
        dictionary.registerWord("with", PartOfSpeech.PREPOSITION);
        dictionary.registerWord("golden", PartOfSpeech.ADJECTIVE);
        dictionary.registerWord("key", PartOfSpeech.NOUN);

        var parser = new SentenceParser();
        parser.setDictionary(dictionary);

        var sentence = parser.parse("open the rusty gate with the golden key");

        assertEquals("open", sentence.getVerb());
        assertEquals("rusty gate", sentence.getDirectObject());
        assertEquals("golden key", sentence.getIndirectObject());
        assertEquals("with", sentence.getPreposition());
    }

    @Test
    void testParsePickUpTheBook() {
        var dictionary = new Dictionary();
        dictionary.registerWord("pick up", PartOfSpeech.VERB); // Register "pick up" as a single verb
        dictionary.registerWord("the", PartOfSpeech.ARTICLE);
        dictionary.registerWord("book", PartOfSpeech.NOUN);

        var parser = new SentenceParser();
        parser.setDictionary(dictionary);

        var sentence = parser.parse("pick up the book");

        assertEquals("pick up", sentence.getVerb()); // Expect "pick up" as the verb
        assertEquals("book", sentence.getDirectObject());
        assertNull(sentence.getPreposition());
        assertNull(sentence.getIndirectObject());
    }
}