package org.schildawg;

import org.schildawg.coding.*;
import org.schildawg.game.GameState;
import org.schildawg.world.Demo;
import org.schildawg.world.MainRoom;
import org.schildawg.nlp.*;
import org.schildawg.utils.Console;

import lombok.val;

public final class Main {
    public static void main(String[] args) {
        var dictionary = new Dictionary();
        dictionary.registerWord("a", PartOfSpeech.ARTICLE);
        dictionary.registerWord("an", PartOfSpeech.ARTICLE);
        dictionary.registerWord("the", PartOfSpeech.ARTICLE);

        dictionary.registerWord("at", PartOfSpeech.PREPOSITION);
        dictionary.registerWord("in", PartOfSpeech.PREPOSITION);
        dictionary.registerWord("into", PartOfSpeech.PREPOSITION);
        dictionary.registerWord("to", PartOfSpeech.PREPOSITION);

        dictionary.registerWord("it", PartOfSpeech.NOUN);

        var scanner = new AnnotationScanner();
        var parser = new SentenceParser();
        var dispatcher = new CommandDispatcher();

        var registry = ServiceRegistry.getInstance();
        registry.registerService(SentenceParser.class, parser);
        registry.registerService(Dictionary.class, dictionary);
        registry.registerService(VerbRegistry.class, new VerbRegistry());
        registry.registerService(AnnotationScanner.class, scanner);
        registry.registerService(CommandDispatcher.class, dispatcher);
        registry.autowire();

        scanner.scanForVerbs("org.schildawg.world");
        scanner.scanForNouns("org.schildawg.world");
        scanner.scanForNouns("org.schildawg.coding");

        val room = new MainRoom();
        room.addGameObject(new MoneyChanger());
        room.addGameObject(new Demo());

        val state = new GameState();
        state.setCurrentRoom(room);
        state.addToInventory(new FizzBuzz());
        state.addToInventory(new Palindrome());
        state.addToInventory(new Money("a small amount of [green]money[reset]", 173));
        state.addToInventory(new IntegerArray(new Integer[] {1, 5, 3, 19, 18, 25}));
        room.display();

        while (true) {
            try {
                Console.write(" > ");
                val command = Console.readLn();
                val sentence = parser.parse(command);

                dispatcher.dispatch(sentence, state);
            }
            catch (ParseException e) {
                Console.writeLn(e.getMessage());
            }
            finally {
                Console.writeLn();
            }
        }
    }
}
