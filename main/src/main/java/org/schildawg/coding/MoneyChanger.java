package org.schildawg.coding;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lombok.val;
import org.schildawg.Pair;
import org.schildawg.game.GameObject;
import org.schildawg.game.GameState;
import org.schildawg.nlp.Noun;
import org.schildawg.nlp.Sentence;
import org.schildawg.utils.Console;

/**
 * Write a program to take in a value in cents in return the smallest amount of coins possible.
 */
@Noun(name = "changer", adjectives = {"money", "coin"})
public final class MoneyChanger extends GameObject {
    public static final List<Coin> COINS = new ArrayList<>();
    static {
        COINS.add(new Coin(1, "penny"));
        COINS.add(new Coin(5, "nickel"));
        COINS.add(new Coin(10, "dime"));
        COINS.add(new Coin(25, "quarter"));
    }

    public MoneyChanger() {
        super("a [green]Money Changer[reset]");

        Collections.sort(COINS);
        Collections.reverse(COINS);
    }

    @Override
    public boolean handle(Sentence sentence, GameState state) {
        if ("look".equals(getVerb(sentence.getVerb()))) {
            Console.writeLn("This is a money changer. It can exchange an amount of cents into the smallest number of coins possible.");
            return true;
        }
        else if ("insert".equals(getVerb(sentence.getVerb()))) {
            var directObject = state.findObject(sentence.getDirectObject());
            if (directObject instanceof Money money) {
                Console.writeLn("You insert " + money.getDescription() + ".");
                state.removeFromInventory(directObject);

                var coins = exchange(money.getAmount());
                Console.writeLn("Out pops...");
                for (val pair : coins) {
                    val number = pair.getElement0();
                    val name = pair.getElement1().getName();

                    Console.writeLn( "[cyan]" + number + "[reset] " + plural(number, name));
                }
            }
            else {
                Console.writeLn("You can't insert that.");
            }
            return true;
        }
        return false;
    }


    private String plural(int number, String value) {
        if (number == 1) {
            return value;
        }

        if ("penny".equals(value)) {
            return "pennies";
        }
        return value + "s";
    }
    /**
     * Exchange a total amount for a collection of coins.
     * @param amount amount to exchange.
     * @return a list of pairs consisting of coin and how many.
     */
    public List<Pair<Integer, Coin>> exchange(int amount) {
        int remainder = amount;
        val coins = new ArrayList<Pair<Integer, Coin>>();

        for (val coin : COINS) {
            int number = coin.calculateNumberOfCoins(remainder);
            if (number > 0)
            {
                remainder -= coin.calculateTotalAmount(number);
                coins.add(new Pair<>(number, coin));
            }
        }
        return coins;
    }
}
