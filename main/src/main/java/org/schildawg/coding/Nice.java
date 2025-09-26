package org.schildawg.coding;

import org.schildawg.game.GameObject;
import org.schildawg.game.GameState;
import org.schildawg.nlp.Noun;
import org.schildawg.nlp.Sentence;
import org.schildawg.utils.Console;
import java.util.Arrays;

/**
 * Demo for Nice display!
 */
@Noun(name = "nice")
public class Nice extends GameObject {
    /**
     * Constructor for Nice.
     */
    public Nice() {
        super("a [green]Nice[reset] program");
    }

    @Override
    public boolean handle(Sentence sentence, GameState state) {
        if (sentence.getVerb().equalsIgnoreCase("run")) {
            var array = state.findObject("array");
            if (array instanceof IntegerArray integerArray) {
                int closestDistance = findClosestDistance(integerArray.getNumbers());
                if (closestDistance == -1) {
                    Console.writeLn("Invalid input or not enough numbers to compare.");
                }
                else {
                    Console.writeLn("The closest distance between any two numbers is: [cyan]" + closestDistance + "[reset].");
                }
            }
            else {
                Console.writeLn("You don't have an [green]Integer Array[reset]!");
            }
            return true;
        }
        return false;
    }

    /**
     * Finds the closest distance between any two numbers in the array.
     * @param numbers the array of integers.
     * @return the smallest distance between any two numbers, or -1 if invalid input.
     */
    public static int findClosestDistance(Integer[] numbers) {
        if (numbers == null) {
            return -1; // Return -1 for null input
        }

        // Filter out null values
        Integer[] filteredNumbers = Arrays.stream(numbers)
            .filter(num -> num != null)
            .toArray(Integer[]::new);

        if (filteredNumbers.length < 2) {
            return -1; // Return -1 if fewer than two non-null values
        }

        // Sort the filtered array
        Arrays.sort(filteredNumbers);

        // Find the smallest difference
        int closestDistance = Integer.MAX_VALUE;
        for (int i = 1; i < filteredNumbers.length; i++) {
            closestDistance = Math.min(closestDistance, filteredNumbers[i] - filteredNumbers[i - 1]);
        }

        return closestDistance;
    }
}