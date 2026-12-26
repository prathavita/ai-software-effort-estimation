package com.effortestimation.preprocessing;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.Locale;

public class TextPreprocessor {

    private static final Set<String> STOP_WORDS = Set.of(
        "a", "an", "the", "is", "are", "was", "were",
        "be", "been", "being", "to", "of", "in",
        "on", "at", "for", "with", "by", "from",
        "and", "or", "as", "it", "this", "that",
        "these", "those"
    );

    public static String normalize(String text) {

        if (text == null || text.isBlank()) {
            return "";
        }

        return text.toLowerCase(Locale.ROOT)
                   .replaceAll("[^a-z0-9+#]+", " ")
                   .trim();
    }

    public static List<String> tokenize(String text) {

        List<String> tokens = new ArrayList<>();

        String normalized = normalize(text);

        if (normalized.isEmpty()) {
            return tokens;
        }

        for (String word : normalized.split("\\s+")) {

            if (!STOP_WORDS.contains(word)) {
                tokens.add(word);
            }
        }

        return tokens;
    }

    public static void main(String[] args) {

        String description =
            "Implement REST API authentication with Role-Based Access Control.";

        System.out.println("Original: " + description);

        System.out.println("Normalized: "
                + normalize(description));

        System.out.println("Tokens: "
                + tokenize(description));
    }
}