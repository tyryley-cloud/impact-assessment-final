package org.example;

import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

/**
 * Comprehensive unit tests for NumberRangeSummarizerImpl.
 *
 * Covers both positive and negative test cases to ensure correctness,
 * robustness, and professional code quality.
 */
public class NumberRangeSummarizerImplTest {

    // Shared test subject
    private final NumberRangeSummarizerImpl summarizer = new NumberRangeSummarizerImpl();

    /* ============================================================
       POSITIVE TEST CASES
       These tests confirm correct behavior for valid, expected inputs.
       ============================================================ */

    /**
     * Test typical valid input scenario with multiple ranges.
     * Verifies correct range grouping and formatting.
     */
    @Test
    public void testSummarizeCollection_ValidInput() {
        Collection<Integer> numbers = Arrays.asList(1,3,6,7,8,12,13,14,15,21,22,23,24,31);
        String expected = "1,3,6-8,12-15,21-24,31";
        assertEquals(expected, summarizer.summarizeCollection(numbers));
    }

    /**
     * Test input where all numbers are consecutive.
     * Expected: one continuous range.
     */
    @Test
    public void testSequentialNumbers() {
        Collection<Integer> input = Arrays.asList(1,2,3,4,5);
        String expected = "1-5";
        assertEquals(expected, summarizer.summarizeCollection(input));
    }

    /**
     * Test single number (no range).
     */
    @Test
    public void testSingleNumber() {
        Collection<Integer> input = Collections.singletonList(42);
        assertEquals("42", summarizer.summarizeCollection(input));
    }

    /**
     * Test collection with gaps, producing multiple short ranges.
     */
    @Test
    public void testCollectionWithGaps() {
        Collection<Integer> input = Arrays.asList(1,2,4,5,7,8,10);
        String expected = "1-2,4-5,7-8,10";
        assertEquals(expected, summarizer.summarizeCollection(input));
    }

    /**
     * Test that duplicate numbers do not affect summarization.
     */
    @Test
    public void testInputWithDuplicates() {
        String input = "1,2,2,3,3,4";
        String expected = "1-4";
        assertEquals(expected, summarizer.summarizeCollection(summarizer.collect(input)));
    }

    /**
     * Test that unsorted input is sorted before summarization.
     */
    @Test
    public void testUnsortedInput() {
        String input = "5,1,4,2,3";
        String expected = "1-5";
        assertEquals(expected, summarizer.summarizeCollection(summarizer.collect(input)));
    }

    /**
     * Test empty input handling for both methods.
     */
    @Test
    public void testEmptyInput() {
        assertTrue(summarizer.collect("").isEmpty());
        assertEquals("", summarizer.summarizeCollection(Collections.emptyList()));
    }

    /**
     * Test null input handling for both methods.
     * Ensures no NullPointerExceptions are thrown.
     */
    @Test
    public void testNullInput() {
        assertTrue(summarizer.collect(null).isEmpty());
        assertEquals("", summarizer.summarizeCollection(null));
    }

    /* ============================================================
       NEGATIVE TEST CASES
       These tests confirm that invalid or unexpected input is handled properly.
       ============================================================ */

    /**
     * Test invalid input with alphabetic characters.
     * Expects NumberFormatException due to "a".
     */
    @Test(expected = NumberFormatException.class)
    public void testInvalidCharacters_ThrowsException() {
        summarizer.collect("1,a,3");
    }

    /**
     * Test invalid input with special characters.
     * Expects NumberFormatException due to "$".
     */
    @Test(expected = NumberFormatException.class)
    public void testInvalidSpecialCharacters_ThrowsException() {
        summarizer.collect("1,$,2");
    }

    /**
     * Test invalid input with extra commas and spaces.
     * The collect() method should ignore blanks and parse valid numbers only.
     */
    @Test
    public void testInputWithExtraCommasAndSpaces() {
        String input = "1, , 2,  ,3";
        Collection<Integer> expected = Arrays.asList(1,2,3);
        assertEquals(expected, new ArrayList<>(summarizer.collect(input)));
    }

    /**
     * Test negative numbers and ensure summarization still works.
     */
    @Test
    public void testNegativeNumbers() {
        String input = "-3,-2,-1,0,1,3,5";
        String expected = "-3-1,3,5";
        assertEquals(expected, summarizer.summarizeCollection(summarizer.collect(input)));
    }

    /**
     * Test input with extremely large numbers.
     * Ensures no overflow and proper grouping still occurs.
     */
    @Test
    public void testLargeNumbers() {
        String input = "1000000,1000001,1000002,2000000";
        String expected = "1000000-1000002,2000000";
        assertEquals(expected, summarizer.summarizeCollection(summarizer.collect(input)));
    }

    /**
     * Test input with a mix of negative and positive numbers.
     * Ensures logic correctly handles transitions across zero.
     */
    @Test
    public void testMixedNegativeAndPositive() {
        String input = "-2,-1,0,1,3,4";
        String expected = "-2-1,3-4";
        assertEquals(expected, summarizer.summarizeCollection(summarizer.collect(input)));
    }
}