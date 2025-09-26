package org.schildawg.coding;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import lombok.val;

public class MoneyChangerTest {
    @Test
    public void testExchange() {
        val moneyChanger = new MoneyChanger();

        val coins = moneyChanger.exchange(168);

        val quarters = coins.get(0);
        assertEquals(6, (int) quarters.getElement0());
        assertEquals("quarter", quarters.getElement1().getName());

        val dimes = coins.get(1);
        assertEquals(1, (int) dimes.getElement0());
        assertEquals("dime", dimes.getElement1().getName());

        val nickels = coins.get(2);
        assertEquals(1, (int) nickels.getElement0());
        assertEquals("nickel", nickels.getElement1().getName());

        val pennies = coins.get(3);
        assertEquals(3, (int) pennies.getElement0());
        assertEquals("penny", pennies.getElement1().getName());
    }

    @Test
    public void testNoZeroes() {
        val moneyChanger = new MoneyChanger();

        val coins = moneyChanger.exchange(0);

        assertTrue(coins.isEmpty());
    }
}