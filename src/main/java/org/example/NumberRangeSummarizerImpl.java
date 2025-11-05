package org.example;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Implementation of NumberRangeSummarizer interface.
 * Produces a comma-delimited list of numbers, grouping sequential numbers into ranges.
 *
 * Example:
 * Input:  "1,3,6,7,8,12,13,14,15,21,22,23,24,31"
 * Output: "1,3,6-8,12-15,21-24,31"
 */
public class NumberRangeSummarizerImpl implements NumberRangeSummarizer {

    @Override
    public Collection<Integer> collect(String input) {
        if (input == null || input.trim().isEmpty()) {
            return Collections.emptyList();
        }

        return Arrays.stream(input.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(Integer::parseInt)
                .sorted()
                .collect(Collectors.toList());
    }

    @Override
    public String summarizeCollection(Collection<Integer> input) {
        if (input == null || input.isEmpty()) {
            return "";
        }

        List<Integer> numbers = new ArrayList<>(input);
        Collections.sort(numbers);

        StringBuilder result = new StringBuilder();
        int rangeStart = numbers.get(0);
        int previous = rangeStart;

        for (int i = 1; i < numbers.size(); i++) {
            int current = numbers.get(i);
            if (current - previous > 1) {
                appendRange(result, rangeStart, previous);
                rangeStart = current;
            }
            previous = current;
        }

        appendRange(result, rangeStart, previous);
        return result.toString();
    }

    private void appendRange(StringBuilder result, int start, int end) {
        if (result.length() > 0) {
            result.append(",");
        }
        if (start == end) {
            result.append(start);
        } else {
            result.append(start).append("-").append(end);
        }
    }
}