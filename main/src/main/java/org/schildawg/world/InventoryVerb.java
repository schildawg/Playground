package org.schildawg.world;

import org.schildawg.game.GameState;
import org.schildawg.nlp.Handler;
import org.schildawg.nlp.Sentence;
import org.schildawg.nlp.Verb;
import org.schildawg.utils.Console;

@Verb({"inventory", "inv", "items"})
public class InventoryVerb implements Handler {
    @Override
    public boolean handle(Sentence sentence, GameState state) {
        Console.writeLn("You are carrying");
        for (var item : state.getInventory()) {
            Console.writeLn(" - " + item.getDescription());
        }

        return true;
    }
}
