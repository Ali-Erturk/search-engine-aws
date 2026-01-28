package indexer;

import java.util.*;

public class DocumentParser {
    private DocumentParser() {}

    public static List<String> tokenize(String content) {
        if (content == null) return Collections.emptyList();

        String normalized = content
                .toLowerCase()
                .replaceAll("[^a-z0-9\\s]", " ");

        String[] parts = normalized.trim().split("\\s+");
        List<String> tokens = new ArrayList<>();

        for (String p : parts) {
            if (!p.isBlank()) tokens.add(p);
        }

        return tokens;
    }
}
