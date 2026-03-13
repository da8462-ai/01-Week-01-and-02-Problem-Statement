import java.util.*;

public class Problem4 {

    private HashMap<String, Set<String>> ngramIndex = new HashMap<>();
    private int N = 5;

    public void addDocument(String docId, String text) {

        String[] words = text.split("\\s+");

        for (int i = 0; i <= words.length - N; i++) {

            StringBuilder gram = new StringBuilder();

            for (int j = 0; j < N; j++) {
                gram.append(words[i + j]).append(" ");
            }

            String ngram = gram.toString().trim();

            ngramIndex.putIfAbsent(ngram, new HashSet<>());
            ngramIndex.get(ngram).add(docId);
        }
    }

    public void analyzeDocument(String docId, String text) {

        String[] words = text.split("\\s+");
        Map<String, Integer> similarity = new HashMap<>();

        int total = 0;

        for (int i = 0; i <= words.length - N; i++) {

            String gram = "";

            for (int j = 0; j < N; j++)
                gram += words[i + j] + " ";

            gram = gram.trim();

            if (ngramIndex.containsKey(gram)) {

                for (String d : ngramIndex.get(gram)) {
                    similarity.put(d, similarity.getOrDefault(d, 0) + 1);
                }
            }

            total++;
        }

        for (String d : similarity.keySet()) {
            double percent = similarity.get(d) * 100.0 / total;
            System.out.println("Similarity with " + d + ": " + percent + "%");
        }
    }

    public static void main(String[] args) {

        Problem4 detector = new Problem4();

        detector.addDocument("essay_089",
                "machine learning is transforming the world of artificial intelligence");

        detector.addDocument("essay_092",
                "machine learning is transforming the world of artificial intelligence rapidly");

        detector.analyzeDocument("essay_123",
                "machine learning is transforming the world of artificial intelligence today");
    }
}
