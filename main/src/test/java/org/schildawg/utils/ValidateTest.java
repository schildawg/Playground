package org.schildawg.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import lombok.val;

/**
 * Tests for Validate utility.
 */
public class ValidateTest {
    /**
     * Tests that Validate.notNull throws exception when null.
     */
    @Test
    public void testValidateNotNull() {
        val exception = assertThrows(NullPointerException.class,
            () -> Validate.notNull(null, "parameter must not be null"));

        assertEquals("parameter must not be null", exception.getMessage());
    }

    /**
     * Tests that Validate.notNull doesn't throw if not null.
     */
    @Test
    public void testValidateNotNullNoThrow() {
        Validate.notNull("test", "parameter must not be null");
    }


}