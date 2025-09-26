package org.schildawg.coding;

import lombok.val;
import org.schildawg.utils.Validate;

import java.util.Objects;

/**
 * Write a program to determine if a word is a palindrome.
 */
public final class Word {
    private final String value;

    /**
     * Constructor.
     * @param value the word.
     * @throws NullPointerException if value is null.
     */
    public Word(final String value) throws NullPointerException {
        Validate.notNull(value, "value must not be null");

        this.value = value;
    }

    @Override
    public String toString() {
        return value;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Word word = (Word) o;
        return Objects.equals(value, word.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    /**
     * Returns true if palindrome.
     * @return true if palindrome; false otherwise.
     */
    public boolean IsPalindrome() {
        return value.equalsIgnoreCase(reverse());
    }

    /**
     * Returns the word in reverse.
     * @return the word in reverse.
     */
    public String reverse() {
        return new StringBuilder(value).reverse().toString();
    }
}
