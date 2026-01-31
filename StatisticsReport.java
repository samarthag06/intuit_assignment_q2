import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Responsible for computing statistics from the word frequency map
 * and formatting/exporting the report to a file.
 */
public class StatisticsReport {

    private int totalWordCount;
    private int uniqueWordCount;
    private double averageWordLength;
    private String longestWord;
    private String mostFrequentWord;
    private int mostFrequentCount;

    private final List<String> reportLines = new ArrayList<>();

    /**
     * Computes statistics from the given word frequency map and prepares
     * the report content in memory.
     *
     * @param wordMap word -> frequency map from WordCounter
     */
    public void generateReport(Map<String, Integer> wordMap) {
        reportLines.clear();
        if (wordMap == null || wordMap.isEmpty()) {
            totalWordCount = 0;
            uniqueWordCount = 0;
            averageWordLength = 0.0;
            longestWord = "";
            mostFrequentWord = "";
            mostFrequentCount = 0;
            reportLines.add("No words to analyze.");
            return;
        }

        uniqueWordCount = wordMap.size();
        int totalChars = 0;
        longestWord = "";
        mostFrequentWord = "";
        mostFrequentCount = 0;
        totalWordCount = 0;

        for (Map.Entry<String, Integer> entry : wordMap.entrySet()) {
            String word = entry.getKey();
            int count = entry.getValue();
            totalWordCount += count;
            totalChars += word.length() * count;
            if (word.length() > longestWord.length()) {
                longestWord = word;
            }
            if (count > mostFrequentCount
                    || (count == mostFrequentCount && mostFrequentWord != null && word.compareToIgnoreCase(mostFrequentWord) < 0)) {
                mostFrequentCount = count;
                mostFrequentWord = word;
            }
        }

        averageWordLength = totalWordCount > 0
            ? (double) totalChars / totalWordCount
            : 0.0;

        formatReport();
    }

    private void formatReport() {
        reportLines.add("==================================================");
        reportLines.add("         TEXT DOCUMENT ANALYSIS REPORT");
        reportLines.add("==================================================");
        reportLines.add("");
        reportLines.add("--- Summary Statistics ---");
        reportLines.add("Total valid word count: " + totalWordCount);
        reportLines.add("Unique word count: " + uniqueWordCount);
        reportLines.add(String.format("Average word length: %.2f", averageWordLength));
        reportLines.add("Longest word: " + longestWord);
        reportLines.add("Most frequent word: \"" + mostFrequentWord + "\" (count: " + mostFrequentCount + ")");
        reportLines.add("");
        reportLines.add("==================================================");
    }

    /**
     * Writes the generated report to the specified output file.
     * Must call generateReport() before this method.
     *
     * @param outputFilePath path for the output report file
     * @throws IOException if the file cannot be written
     */
    public void exportReport(String outputFilePath) throws IOException {
        Path path = Paths.get(outputFilePath);
        Files.write(path, reportLines, StandardCharsets.UTF_8);
    }

    /**
     * Returns the report content as a list of lines (for console or testing).
     *
     * @return list of report lines
     */
    public List<String> getReportLines() {
        return new ArrayList<>(reportLines);
    }

    public int getTotalWordCount() {
        return totalWordCount;
    }

    public int getUniqueWordCount() {
        return uniqueWordCount;
    }

    public double getAverageWordLength() {
        return averageWordLength;
    }

    public String getLongestWord() {
        return longestWord;
    }

    public String getMostFrequentWord() {
        return mostFrequentWord;
    }
}
