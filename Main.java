import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * Main driver for the Text Document Analyzer.
 * Reads an input text file, processes it, prints top N words and prefix matches,
 * and exports the statistics report to an output file.
 */
public class Main {

    private static final String DEFAULT_INPUT_FILE = "sample_input.txt";
    private static final String DEFAULT_OUTPUT_FILE = "report.txt";
    private static final String DEFAULT_PREFIX = "pro";
    private static final int TOP_N = 10;

    public static void main(String[] args) {
        String inputFilePath = args.length > 0 ? args[0] : DEFAULT_INPUT_FILE;
        String outputFilePath = args.length > 1 ? args[1] : DEFAULT_OUTPUT_FILE;
        String prefix = args.length > 2 ? args[2] : DEFAULT_PREFIX;

        TextReader reader = new TextReader();
        WordCounter counter = new WordCounter();
        StatisticsReport report = new StatisticsReport();

        try {
            System.out.println("Reading and normalizing: " + inputFilePath);
            String normalizedText = reader.readAndNormalize(inputFilePath);

            System.out.println("Processing text...");
            counter.processText(normalizedText);
            Map<String, Integer> wordFrequencies = counter.getWordFrequencies();

            if (wordFrequencies.isEmpty()) {
                System.out.println("No valid words found in the document.");
                report.generateReport(wordFrequencies);
                report.exportReport(outputFilePath);
                System.out.println("Report exported to: " + outputFilePath);
                return;
            }

            report.generateReport(wordFrequencies);

            System.out.println("\n--- Top " + TOP_N + " Most Frequent Words ---");
            List<Map.Entry<String, Integer>> topWords = counter.getTopNWords(TOP_N);
            for (int i = 0; i < topWords.size(); i++) {
                Map.Entry<String, Integer> entry = topWords.get(i);
                System.out.println((i + 1) + ". " + entry.getKey() + " : " + entry.getValue());
            }

            System.out.println("\n--- Words Starting With \"" + prefix + "\" ---");
            List<String> prefixWords = counter.getWordsStartingWith(prefix);
            if (prefixWords.isEmpty()) {
                System.out.println("(none)");
            } else {
                for (String word : prefixWords) {
                    System.out.println("  " + word + " (" + wordFrequencies.get(word) + ")");
                }
            }

            System.out.println("\nExporting report to: " + outputFilePath);
            report.exportReport(outputFilePath);
            System.out.println("Done.");

        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
