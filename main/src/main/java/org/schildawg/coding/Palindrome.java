package org.schildawg.coding;

import lombok.val;
import org.schildawg.game.GameObject;
import org.schildawg.game.GameState;
import org.schildawg.nlp.Noun;
import org.schildawg.nlp.Sentence;
import org.schildawg.utils.Console;

@Noun(name = "palindrome")
public class Palindrome extends GameObject {
    public Palindrome() {
        super("a [green]Palindrome[reset] program");
    }

    @Override
    public boolean handle(Sentence sentence, GameState state) {
        var verb = getVerb(sentence.getVerb());
        if ("run".equals(verb)) {
            Console.write(" What word? ");
            val word = new Word(Console.readLn());

            Console.writeLn("[yellow]" + word.toString().toUpperCase() + "[reset] " +
                (word.IsPalindrome() ? "is" : "isn't") +
                " palindrome of " +
                "[yellow]" + word.reverse().toUpperCase() + "[reset]");
            return true;
        }
        return false;
    }
}