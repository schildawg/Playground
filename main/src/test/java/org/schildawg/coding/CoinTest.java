package org.schildawg.coding;

import lombok.val;
import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CoinTest {
    @Test
    public void testIllegalArguments() {
        val ex = assertThrows(IllegalArgumentException.class,
                () -> new Coin(-1, "dime"));

        assertEquals("value must be greater than 0.", ex.getMessage());
    }

    @Test
    public void testIllegalArguments2() {
        val ex = assertThrows(IllegalArgumentException.class,
                () -> new Coin(0, "dime"));

        assertEquals("value must be greater than 0.", ex.getMessage());
    }

    @Test
    public void testIllegalArguments3() {
        val ex = assertThrows(IllegalArgumentException.class,
                () -> new Coin(1, null));

        assertEquals("name must not be null or blank.", ex.getMessage());
    }

    @Test
    public void testIllegalArguments4() {
        val ex = assertThrows(IllegalArgumentException.class,
                () -> new Coin(1, null));

        assertEquals("name must not be null or blank.", ex.getMessage());
    }

    @Test
    public void testConstructor() {
        val coin = new Coin(1, "Penny");

        assertEquals(1, coin.getValue());
        assertEquals("Penny", coin.getName());
    }

    /**
     * Tests toString().
     */
    @Test
    public void testToString()  {
        val coin = new Coin(1, "Penny");

        assertEquals("Coin(value=1, name=Penny)", coin.toString());
    }

    /**
     * Tests the equals/hashcode contract has been satisfied.
     */
    @Test
    public void testEqualsHashCode() {
        EqualsVerifier.forClass(Coin.class).usingGetClass().verify();
    }

    /**
     * Tests compareTo()
     */
    @Test
    public void testCompareTo() {
        val penny = new Coin(1, "Penny");
        val dime = new Coin(10, "Dime");

        assertEquals(0, penny.compareTo(penny));
        assertEquals(-1, penny.compareTo(dime));
        assertEquals(1, dime.compareTo(penny));
    }

    /**
     * Calculates number of coins for an amount.
     */
    public void testNumberOfCoins() {
        val quarter = new Coin(25, "Quarter");
        val numberOfCoins = quarter.calculateNumberOfCoins(166);


        assertEquals(6, numberOfCoins);
    }

    /**
     * Calculates total amount from number of coins.
     */
    public void testTotalAmount() {
        val quarter = new Coin(25, "Quarter");
        val amount = quarter.calculateTotalAmount(6);


        assertEquals(150, amount);
    }
}