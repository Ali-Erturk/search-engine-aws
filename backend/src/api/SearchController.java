package api;

import indexer.InvertedIndex;
import indexer.DocumentParser;
import search.SearchService;

import java.util.*;

public class SearchController {
    private final InvertedIndex index;
    private final SearchService searchService;
    private final Map<String, String> documents; // docId -> content

    public SearchController() {
        this.index = new InvertedIndex();
        this.searchService = new SearchService(index);
        this.documents = new HashMap<>();
    }

    // --- "REST-like" methods (repo-friendly without framework dependencies) ---

    // POST /documents
    public void addDocument(String docId, String content) {
        documents.put(docId, content);

        List<String> tokens = DocumentParser.tokenize(content);
        index.addDocument(docId, tokens);
    }

    // GET /search?q=...
    public List<SearchResult> search(String query) {
        return searchService.search(query);
    }

    public void seedDemoDocuments() {
        addDocument("doc-1", "AWS EC2 hosts backend services and REST APIs.");
        addDocument("doc-2", "S3 stores documents for indexing and retrieval.");
        addDocument("doc-3", "Lambda can trigger indexing jobs when new documents appear.");
        addDocument("doc-4", "Keyword search uses an inverted index to find matching documents quickly.");
    }

    // Lightweight DTO for results (what an API would return as JSON)
    public static class SearchResult {
        public final String docId;
        public final int score;

        public SearchResult(String docId, int score) {
            this.docId = docId;
            this.score = score;
        }

        @Override
        public String toString() {
            return "SearchResult{docId='" + docId + "', score=" + score + "}";
        }
    }
}
