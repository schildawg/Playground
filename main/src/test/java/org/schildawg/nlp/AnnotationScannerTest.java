package org.schildawg.nlp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class AnnotationScannerTest {

    private Dictionary dictionary;
    private AnnotationScanner annotationScanner;

    @BeforeEach
    void setUp() {
        dictionary = new Dictionary();
        annotationScanner = new AnnotationScanner();
        annotationScanner.setDictionary(dictionary);
        annotationScanner.setVerbRegistry(new VerbRegistry());
    }

    @Test
    void testScanForVerbsRegistersAnnotatedClassVerbs() {
        // Assuming there is a test package with classes annotated with @Verb
        annotationScanner.scanForVerbs("org.schildawg.nlp.testdata");

        // Verify that verbs from annotated classes are registered
        assertTrue(dictionary.isTypeOfSpeech("run", PartOfSpeech.VERB));
        assertTrue(dictionary.isTypeOfSpeech("jump", PartOfSpeech.VERB));
    }

    @Test
    void testScanForVerbsWithNoAnnotatedClasses() {
        // Scan a package with no annotated classes
        annotationScanner.scanForVerbs("org.schildawg.nlp.empty");

        // Verify that no verbs are registered
        assertTrue(dictionary.getPartsOfSpeech("run").isEmpty());
        assertTrue(dictionary.getPartsOfSpeech("jump").isEmpty());
    }

    @Test
    void testScanForVerbsHandlesMultiWordVerbs() {
        // Assuming there is a test package with classes annotated with @Verb
        annotationScanner.scanForVerbs("org.schildawg.nlp.testdata");

        // Verify that multi-word verbs are registered
        assertTrue(dictionary.isTypeOfSpeech("pick up", PartOfSpeech.VERB));
    }

    @Test
    void testScanForNounsRegistersAnnotatedClassNouns() {
        // Assuming there is a test package with classes annotated with @Noun
        annotationScanner.scanForNouns("org.schildawg.nlp.testdata");

        // Verify that nouns from annotated classes are registered
        assertTrue(dictionary.isTypeOfSpeech("key", PartOfSpeech.NOUN));
    }

    @Test
    void testScanForNounsRegistersAnnotatedClassAdjectives() {
        // Assuming there is a test package with classes annotated with @Noun
        annotationScanner.scanForNouns("org.schildawg.nlp.testdata");

        // Verify that adjectives from annotated classes are registered
        assertTrue(dictionary.isTypeOfSpeech("golden", PartOfSpeech.ADJECTIVE));
        assertTrue(dictionary.isTypeOfSpeech("rusty", PartOfSpeech.ADJECTIVE));
    }

    @Test
    void testScanForNounsWithNoAnnotatedClasses() {
        // Scan a package with no annotated classes
        annotationScanner.scanForNouns("org.schildawg.nlp.empty");

        // Verify that no nouns or adjectives are registered
        assertTrue(dictionary.getPartsOfSpeech("key").isEmpty());
        assertTrue(dictionary.getPartsOfSpeech("golden").isEmpty());
    }
}