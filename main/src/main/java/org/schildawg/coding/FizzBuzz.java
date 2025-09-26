package org.schildawg.coding;

import org.schildawg.game.GameObject;
import org.schildawg.game.GameState;
import org.schildawg.nlp.Noun;
import org.schildawg.nlp.Sentence;
import org.schildawg.utils.Console;

/**
 * Write a program that prints the numbers from 1 to 100
 *    For numbers divisible by 3, print “Fizz”
 *    For numbers divisible by 5, print “Buzz”
 *    For numbers divisible by both 3 and 5, print “FizzBuzz”
 */
@Noun(name = "fizzbuzz")
public final class FizzBuzz extends GameObject {
    /**
     * Constructor for FizzBuzz.
     */
    public FizzBuzz() {
        super("a [green]FizzBuzz[reset] program");
    }

    /**
     * Run FizzBuzz to 100.
     */
    @Override
    public boolean handle(Sentence sentence, GameState state) {
        var verb = getVerb(sentence.getVerb().toLowerCase());
        if ("look".equals(verb)) {
            Console.writeLn("This is a FizzBuzz program. It prints numbers from 1 to 100, replacing multiples of 3 with 'Fizz', multiples of 5 with 'Buzz', and multiples of both with 'FizzBuzz'.[reset]");
            return true;
        }
        else if ("run".equals(verb)) {
            runTill(100);
            return true;
        }
        return false;
    }

    /**
     * Run FizzBuzz till a given number.
     * @param end the number.
     */
    public void runTill(int end) {
        for (int i = 1; i <= end; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                Console.writeLn("[green]FizzBuzz[reset]");
            }
            else if (i % 3 == 0) {
                Console.writeLn("[green]Fizz[reset]");
            }
            else if (i % 5 == 0) {
                Console.writeLn("[green]Buzz[reset]");
            }
            else {
                Console.writeLn(String.valueOf(i));
            }
        }
    }
}
