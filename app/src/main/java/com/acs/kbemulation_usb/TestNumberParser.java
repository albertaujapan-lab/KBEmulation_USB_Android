package com.acs.kbemulation_usb;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Parses and validates test number specifications such as "1-20", "1,3,5", or "1-3, 6-8".
 */
final class TestNumberParser {

    static final int MIN_TEST_NO = 1;
    static final int MAX_TEST_NO_ENGLISH = 45;
    static final int MAX_TEST_NO_OTHER = 31;

    private TestNumberParser() {
    }

    static int getMaxTestNo(@Nullable String language) {
        if ("English".equalsIgnoreCase(language)) {
            return MAX_TEST_NO_ENGLISH;
        }
        return MAX_TEST_NO_OTHER;
    }

    @NonNull
    static List<Integer> parse(@Nullable String input, int maxTestNo) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Test No cannot be empty (valid range: " + MIN_TEST_NO + "-" + maxTestNo + ").");
        }

        String[] tokens = input.split(",", -1);
        Set<Integer> result = new LinkedHashSet<>();

        for (String rawToken : tokens) {
            String token = rawToken.trim();
            if (token.isEmpty()) {
                throw new IllegalArgumentException(
                        "Invalid Test No format in \"" + input.trim() + "\".");
            }

            if (token.contains("-")) {
                String[] bounds = token.split("-", -1);
                if (bounds.length != 2) {
                    throw new IllegalArgumentException(
                            "Invalid range \"" + token + "\" in Test No.");
                }

                int start = parsePositiveInt(bounds[0].trim(), token);
                int end = parsePositiveInt(bounds[1].trim(), token);

                validateRange(start, maxTestNo);
                validateRange(end, maxTestNo);

                if (start > end) {
                    throw new IllegalArgumentException(
                            "Range start (" + start + ") cannot be greater than end (" + end + ").");
                }

                for (int i = start; i <= end; i++) {
                    result.add(i);
                }
            } else {
                int num = parsePositiveInt(token, token);
                validateRange(num, maxTestNo);
                result.add(num);
            }
        }

        if (result.isEmpty()) {
            throw new IllegalArgumentException("No valid test numbers specified.");
        }

        return new ArrayList<>(result);
    }

    private static int parsePositiveInt(@NonNull String text, @NonNull String contextToken) {
        if (text.isEmpty()) {
            throw new IllegalArgumentException(
                    "Invalid value in \"" + contextToken + "\".");
        }
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c < '0' || c > '9') {
                throw new IllegalArgumentException(
                        "Invalid number \"" + text + "\" in Test No.");
            }
        }
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Number out of range \"" + text + "\" in Test No.", e);
        }
    }

    private static void validateRange(int value, int maxTestNo) {
        if (value < MIN_TEST_NO || value > maxTestNo) {
            throw new IllegalArgumentException(
                    "Test No " + value + " is out of range (" + MIN_TEST_NO + "-" + maxTestNo + ").");
        }
    }
}
