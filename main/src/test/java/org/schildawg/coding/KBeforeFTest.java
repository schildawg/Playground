package org.schildawg.coding;

import static org.junit.jupiter.api.Assertions.*;
import lombok.val;
import org.junit.jupiter.api.Test;

public class KBeforeFTest {
    @Test
    public void testReplace() {
        val kbeforef = new KBeforeF();

        assertEquals("Kforce", kbeforef.insert("force"), "force should be Kforce");
        assertEquals("KfluKfKfy", kbeforef.insert("fluffy"), "fluffy should be KfluKfKfy");
        assertEquals("nothing", kbeforef.insert("nothing"), "nothing should be nothing");
        assertEquals("KFed", kbeforef.insert("Fed"), "Fed should be KFed");
    }
}