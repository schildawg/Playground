package org.schildawg.nlp;

import lombok.Setter;

import org.reflections.Reflections;

/**
 * Utility class for scanning packages and processing annotations.
 */
public class AnnotationScanner {
    @Setter
    private Dictionary dictionary;

    @Setter
    private VerbRegistry verbRegistry;

    /**
     * Scans a package for classes annotated with @Verb and registers their values with both the dictionary and verb registry.
     *
     * @param packageName The package to scan.
     */
    public void scanForVerbs(String packageName) {
        var reflections = new Reflections(packageName);

        // Scan for classes annotated with @Verb
        var annotatedClasses = reflections.getTypesAnnotatedWith(Verb.class);
        for (var clazz : annotatedClasses) {
            var verbAnnotation = clazz.getAnnotation(Verb.class);

            try {
                // Create a new instance of the class
                var handlerInstance = clazz.getDeclaredConstructor().newInstance();

                // Ensure the instance implements Handler
                if (handlerInstance instanceof Handler) {
                    for (var verb : verbAnnotation.value()) {
                        dictionary.registerWord(verb, PartOfSpeech.VERB);
                        verbRegistry.registerVerb(verb, clazz.asSubclass(Handler.class));
                    }
                }
                else {
                    throw new IllegalArgumentException("Class " + clazz.getName() + " annotated with @Verb must implement Handler.");
                }
            }
            catch (ReflectiveOperationException e) {
                throw new RuntimeException("Failed to instantiate class: " + clazz.getName(), e);
            }
        }
    }

    public void scanForNouns(String basePackage) {
        if (dictionary == null) {
            throw new IllegalStateException("Dictionary has not been set.");
        }

        var reflections = new Reflections(basePackage);
        var nounClasses = reflections.getTypesAnnotatedWith(Noun.class);

        for (var nounClass : nounClasses) {
            var nounAnnotation = nounClass.getAnnotation(Noun.class);
            if (nounAnnotation != null) {
                dictionary.registerWord(nounAnnotation.name(), PartOfSpeech.NOUN);
                for (String adjective : nounAnnotation.adjectives()) {
                    dictionary.registerWord(adjective, PartOfSpeech.ADJECTIVE);
                }
            }
        }
    }
}