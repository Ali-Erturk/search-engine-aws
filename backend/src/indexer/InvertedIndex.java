package indexer;

import java.util.*;

public class InvertedIndex {
    // term -> docId -> term frequency
    private final Map<String, Map<String, Integer>> index = new HashMap<>();

    public void addDocument(String docId, List<String> tokens) {
        for (String t : tokens) {
            index.putIfAbsent(t, new HashMap<>());
            Map<String, Integer> postings = index.get(t);
            postings.put(docId, postings.getOrDefault(docId, 0) + 1);
        }
    }

    public Map<String, Integer> getPostings(String term) {
        return index.getOrDefault(term, Collections.emptyMap());
    }
}
