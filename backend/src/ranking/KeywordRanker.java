package ranking;

import java.util.*;

public class KeywordRanker {
    // Simple scoring: sum of term frequencies across query terms
    public Map<String, Integer> rank(Map<String, Map<String, Integer>> perTermPostings) {
        Map<String, Integer> scores = new HashMap<>();

        for (Map<String, Integer> postings : perTermPostings.values()) {
            for (Map.Entry<String, Integer> e : postings.entrySet()) {
                String docId = e.getKey();
                int tf = e.getValue();
                scores.put(docId, scores.getOrDefault(docId, 0) + tf);
            }
        }

        return scores;
    }
}
