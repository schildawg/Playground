package org.schildawg.world;

import org.junit.jupiter.api.Test;
import org.schildawg.game.GameState;
import org.schildawg.nlp.Sentence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DemoTest {
    @Test
    public void testTest() {
        var demo = new Demo();

        demo.handle(new Sentence("look", "demo", null, null), new GameState());
    }
}