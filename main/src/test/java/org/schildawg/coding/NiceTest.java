package org.schildawg.coding;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NiceTest {
    @Test
    void testFindClosestDistanceValidInput() {
        // Test with a normal array
        Integer[] numbers1 = {1, 5, 3, 19, 18, 25};
        assertEquals(1, Nice.findClosestDistance(numbers1), "Closest distance should be 1");

        // Test with duplicate numbers
        Integer[] numbers2 = {4, 4, 7, 10};
        assertEquals(0, Nice.findClosestDistance(numbers2), "Closest distance should be 0");

        // Test with unsorted input
        Integer[] numbers3 = {10, 2, 14, 1, 7};
        assertEquals(1, Nice.findClosestDistance(numbers3), "Closest distance should be 1");
    }

    @Test
    void testFindClosestDistanceInvalidInput() {
        // Test with null input
        assertEquals(-1, Nice.findClosestDistance(null), "Should return -1 for null input");

        // Test with less than two elements
        Integer[] numbers1 = {1};
        assertEquals(-1, Nice.findClosestDistance(numbers1), "Should return -1 for insufficient elements");

        // Test with all null values
        Integer[] numbers2 = {null, null, null};
        assertEquals(-1, Nice.findClosestDistance(numbers2), "Should return -1 for all null values");

        // Test with empty array
        Integer[] numbers3 = {};
        assertEquals(-1, Nice.findClosestDistance(numbers3), "Should return -1 for empty array");

        // Test with exactly two null values
        Integer[] numbers4 = {null, null};
        assertEquals(-1, Nice.findClosestDistance(numbers4), "Should return -1 for array with two null values");
    }

    @Test
    void testFindClosestDistanceEdgeCases() {
        // Test with exactly two valid values
        Integer[] numbers1 = {1, 2};
        assertEquals(1, Nice.findClosestDistance(numbers1), "Closest distance should be 1");

        // Test with all identical values
        Integer[] numbers2 = {5, 5, 5, 5};
        assertEquals(0, Nice.findClosestDistance(numbers2), "Closest distance should be 0");

        // Test with mixed null and identical values
        Integer[] numbers3 = {null, 5, null, 5, null};
        assertEquals(0, Nice.findClosestDistance(numbers3), "Closest distance should be 0");
    }

    @Test
    void testMatchesNice() {
        Nice niceObject = new Nice();

        // Verify it matches "nice"
        assertTrue(niceObject.matches("nice", new String[]{}), "Should match 'nice'");

        // Verify it does not match "really nice"
        assertFalse(niceObject.matches("really nice", new String[]{}), "Should not match 'really nice'");
    }
}