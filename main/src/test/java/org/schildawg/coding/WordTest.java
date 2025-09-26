package org.schildawg.coding;

import lombok.val;
import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;
import org.schildawg.parser.Token;
import org.schildawg.utils.Validate;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Word.
 */
public class WordTest {
    /**
     * Tests constructor.
     */
    @Test
    public void testConstructor() {
        new Word("word");
    }

    /**
     * Tests constructor with null value.
     */
    @Test
    public void testConstructorNullValue() {
        val ex = assertThrows(NullPointerException.class,
            () -> new Word(null));

        assertEquals("value must not be null", ex.getMessage());
    }

    /**
     * Tests toString().
     */
    @Test
    public void testToString()  {
        val word = new Word("hello");

        assertEquals("hello", word.toString());
    }

    /**
     * Tests the equals/hashcode contract has been satisfied.
     */
    @Test
    public void testEqualsHashCode() {
        EqualsVerifier.forClass(Word.class).usingGetClass().verify();
    }

    /**
     * Tests isPalindrome is true
     */
    public void testIsPalindrome() {
        val word = new Word("racecar");

        assertTrue(word.IsPalindrome());
    }

    /**
     * Tests isPalindrome is false
     */
    public void testIsPalindromeIsFalse() {
        val word = new Word("notapalindrome");

        assertFalse(word.IsPalindrome());
    }

    /**
     * Tests reverse.
     */
    public void testReverse() {
        val word = new Word("notapalindrome");

        assertEquals("emordnilapaton", word.reverse());
    }
}