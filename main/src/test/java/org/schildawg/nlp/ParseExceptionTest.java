package org.schildawg.nlp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParseExceptionTest {

    @Test
    void testParseExceptionWithMessage() {
        var exception = new ParseException("Parsing failed");
        assertEquals("Parsing failed", exception.getMessage());
    }

    @Test
    void testParseExceptionWithMessageAndCause() {
        var cause = new IllegalArgumentException("Invalid argument");
        var exception = new ParseException("Parsing failed", cause);
        assertEquals("Parsing failed", exception.getMessage());
        assertEquals(cause, exception.getCause());
    }
}