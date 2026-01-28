package search;

import api.SearchController;
import indexer.DocumentParser;
import indexer.InvertedIndex;
import ranking.KeywordRanker;

import java.util.*;

public class SearchService {
    private final InvertedIndex index;
    private final KeywordRanker ranker;

    public SearchService(InvertedIndex index) {
        this.index = index;
        this.ranker = new KeywordRanker();
    }

    public List<SearchController.SearchResult> search(String query) {
        List<String> terms = DocumentParser.tokenize(query);
        if (terms.isEmpty()) return Collections.emptyList();

        // Collect postings per term
        Map<String, Map<String, Integer>> perTermPostings = new HashMap<>();
        for (String term : terms) {
            perTermPostings.put(term, index.getPostings(term));
        }

        // Rank docs
        Map<String, Integer> scores = ranker.rank(perTermPostings);

        // Convert to sorted results
        List<SearchController.SearchResult> results = new ArrayList<>();
        for (Map.Entry<String, Integer> e : scores.entrySet()) {
            results.add(new SearchController.SearchResult(e.getKey(), e.getValue()));
        }

        results.sort((a, b) -> Integer.compare(b.score, a.score));
        return results;
    }
}
