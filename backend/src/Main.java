import api.SearchController;

public class Main {
    public static void main(String[] args) {
        // Simple local runner for the API controller (demo-style).
        // In a full deployment, this would be hosted behind an HTTP server on EC2.
        SearchController controller = new SearchController();
        controller.seedDemoDocuments();

        System.out.println("Search Engine Demo Ready.");
        System.out.println("Try: controller.search(\"aws document\")");
    }
}