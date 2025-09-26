package org.schildawg.coding;

import lombok.Getter;
import org.schildawg.game.GameObject;
import org.schildawg.game.GameState;
import org.schildawg.nlp.Noun;
import org.schildawg.nlp.Sentence;
import org.schildawg.utils.Console;

@Noun(name = "money")
public class Money extends GameObject {
   @Getter
   private final int amount;

   public Money(String description, int amount) {
      super(description);

      this.amount = amount;
   }

   @Override
   public boolean handle(Sentence sentence, GameState state) {
      var verb = getVerb(sentence.getVerb().toLowerCase());
      if ("look".equals(verb)) {
         Console.writeLn("Amount is [cyan]" + amount + "[reset] ¢.");
         return true;
      }
      return false;
   }
}
