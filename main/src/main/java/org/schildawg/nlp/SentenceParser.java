package org.schildawg.nlp;

public class SentenceParser {
    private Dictionary dictionary;

    public void setDictionary(Dictionary dictionary) {
        this.dictionary = dictionary;
    }

    public Sentence parse(String sentence) {
        if (dictionary == null) {
            throw new IllegalStateException("Dictionary has not been set.");
        }

        var words = sentence.split("\\s+");
        String verb = null, directObject = null, indirectObject = null, preposition = null;
        var currentNounPhrase = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            var word = words[i];
            var nextWord = (i + 1 < words.length) ? words[i + 1] : "";

            var partsOfSpeech = dictionary.getPartsOfSpeech(word + (nextWord != null ? " " + nextWord : ""));
            if (!partsOfSpeech.isEmpty()) {
                word = word + " " + nextWord;
                i++; // Skip the next word since it's part of the current word
            }
            else {
                partsOfSpeech = dictionary.getPartsOfSpeech(word);
            }

            if (partsOfSpeech.contains(PartOfSpeech.VERB)) {
                if (verb == null) {
                    verb = word;
                }
            }
            else if (partsOfSpeech.contains(PartOfSpeech.ADJECTIVE) || partsOfSpeech.contains(PartOfSpeech.NOUN)) {
                currentNounPhrase.append(word).append(" ");
            }
            else if (partsOfSpeech.contains(PartOfSpeech.PREPOSITION) && preposition == null) {
                preposition = word;
                if (directObject == null) {
                    directObject = currentNounPhrase.toString().trim();
                } else if (indirectObject == null) {
                    indirectObject = currentNounPhrase.toString().trim();
                }
                currentNounPhrase.setLength(0);
            }
            else if (partsOfSpeech.isEmpty()) {
                throw new ParseException("I don't recognize \"" + word + "\".");
            }
        }

        if (directObject == null && currentNounPhrase.length() > 0) {
            directObject = currentNounPhrase.toString().trim();
        }
        else if (indirectObject == null && currentNounPhrase.length() > 0) {
            indirectObject = currentNounPhrase.toString().trim();
        }

        return new Sentence(verb, directObject, indirectObject, preposition);
    }
}