package org.schildawg.coding;

import lombok.Getter;
import org.schildawg.game.GameObject;
import org.schildawg.game.GameState;
import org.schildawg.nlp.Noun;
import org.schildawg.nlp.Sentence;
import org.schildawg.utils.Console;

import java.util.Arrays;

@Noun(name = "array", adjectives = {"integer", "number"})
public class IntegerArray extends GameObject {
    @Getter
    private final Integer[] numbers;

    public IntegerArray(Integer[] numbers) {
        super("an [green]Integer Array[reset]");
        this.numbers = numbers;
    }

    @Override
    public boolean handle(Sentence sentence, GameState state) {
        var verb = getVerb(sentence.getVerb());
        if ("look".equals(verb)) {
            if (numbers == null || numbers.length == 0) {
                Console.writeLn("The array is empty.");
            } else {
                Console.writeLn("The array contains: [cyan]" + Arrays.toString(numbers) + "[reset].");
            }
            return true;
        }
        return false;
    }
}