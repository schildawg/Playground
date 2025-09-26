package org.schildawg.coding;

import org.junit.jupiter.api.Test;
import lombok.val;

import static org.junit.jupiter.api.Assertions.*;

class ArithmeticCarryTest {
    @Test
    public void testArithmeticCarry() throws Exception {
        val carry = new ArithmeticCarry();

        assertEquals(0, carry.numberOfCarryOperations(123, 456), "123, 456");
        assertEquals(3, carry.numberOfCarryOperations(555, 555), "555, 555");
        assertEquals(0, carry.numberOfCarryOperations(900, 11), "900, 11");
        assertEquals(2, carry.numberOfCarryOperations(145, 55), "145, 55");
        assertEquals(0, carry.numberOfCarryOperations(0, 0), "0, 0");
        assertEquals(5, carry.numberOfCarryOperations(1, 99999), "1, 99999");
        assertEquals(5, carry.numberOfCarryOperations(999045, 1055), "999045, 1055" );
        assertEquals(1, carry.numberOfCarryOperations(101, 809), "101, 809");
        assertEquals(1,  carry.numberOfCarryOperations(189, 209), "189, 209");
    }
}