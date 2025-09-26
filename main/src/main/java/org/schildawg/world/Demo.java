package org.schildawg.world;

import org.schildawg.game.GameObject;
import org.schildawg.game.GameState;
import org.schildawg.nlp.Noun;
import org.schildawg.nlp.Sentence;
import org.schildawg.utils.Console;

/**
 * Demo for Fannie Mae
 */
@Noun(name = "demo")
public final class Demo extends GameObject {
    public Demo() {
        super("a [green]Demo[reset] for Fannie Mae");
    }


    @Override
    public boolean handle(Sentence sentence, GameState state) {
        var verb = getVerb(sentence.getVerb().toLowerCase());
        if ("look".equals(verb)) {
            Console.writeLn("It looks like you can [cyan]run[reset] it!");
            return true;
        }
        else if ("run".equals(verb)) {
            Console.writeLn("Hello, Fannie Mae!!!");
            return true;
        }
        return false;
    }
}
