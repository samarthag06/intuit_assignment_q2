import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/**
 * Responsible for tokenizing text, applying filtering rules (min length, stop words),
 * and counting word frequencies.
 */
public class WordCounter {

    private static final Set<String> STOP_WORDS = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);

    static {
        String[] words = {
            "the", "and", "is", "at", "which", "on", "a", "an", "as", "are",
            "was", "were", "been", "be", "have", "has", "had", "do", "does", "did"
        };
        for (String w : words) {
            STOP_WORDS.add(w);
        }
    }

    private Map<String, Integer> wordFrequencies = new HashMap<>();

    /**
     * Processes the given text: tokenizes by whitespace, ignores empty tokens and
     * words with fewer than 3 characters, excludes stop words, and counts frequencies.
     *
     * @param text normalized text to process
     */
    public void processText(String text) {
        wordFrequencies.clear();
        if (text == null || text.isEmpty()) {
            return;
        }
        String[] tokens = text.split("\\s+");
        for (String token : tokens) {
            String word = token.trim();
            if (word.length() < 3) {
                continue;
            }
            if (STOP_WORDS.contains(word)) {
                continue;
            }
            wordFrequencies.merge(word, 1, Integer::sum);
        }
    }

    /**
     * Returns the word frequency map (word -> count).
     *
     * @return unmodifiable view of the word frequency map
     */
    public Map<String, Integer> getWordFrequencies() {
        return Collections.unmodifiableMap(wordFrequencies);
    }

    /**
     * Returns the top N words by frequency (descending). Ties are broken alphabetically.
     *
     * @param n number of top words to return
     * @return list of entries sorted by frequency descending, then alphabetically
     */
    public List<Map.Entry<String, Integer>> getTopNWords(int n) {
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(wordFrequencies.entrySet());
        Collections.sort(entries, new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> a, Map.Entry<String, Integer> b) {
                int freqCompare = Integer.compare(b.getValue(), a.getValue());
                if (freqCompare != 0) {
                    return freqCompare;
                }
                return a.getKey().compareToIgnoreCase(b.getKey());
            }
        });
        int size = Math.min(n, entries.size());
        return new ArrayList<>(entries.subList(0, size));
    }

    /**
     * Returns all words that start with the given prefix (case-insensitive),
     * sorted alphabetically.
     *
     * @param prefix prefix to match (case-insensitive)
     * @return sorted list of matching words
     */
    public List<String> getWordsStartingWith(String prefix) {
        if (prefix == null) {
            prefix = "";
        }
        String lowerPrefix = prefix.toLowerCase();
        List<String> result = new ArrayList<>();
        for (String word : wordFrequencies.keySet()) {
            if (word.toLowerCase().startsWith(lowerPrefix)) {
                result.add(word);
            }
        }
        Collections.sort(result, String.CASE_INSENSITIVE_ORDER);
        return result;
    }
}
