import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Responsible for reading file content from disk and normalizing the text.
 * Normalization: lowercase, remove punctuation, keep only a-z, 0-9, and spaces.
 */
public class TextReader {

    /**
     * Reads the file at the given path and normalizes its content.
     * Normalization: convert to lowercase, remove punctuation, keep only
     * lowercase letters (a-z), digits (0-9), and spaces. All other characters
     * are replaced with spaces.
     *
     * @param filePath path to the plain text file
     * @return normalized text, or empty string if file is empty or read fails
     * @throws IOException if the file cannot be read
     */
    public String readAndNormalize(String filePath) throws IOException {
        Path path = Paths.get(filePath);
        if (!Files.exists(path) || !Files.isRegularFile(path)) {
            throw new IOException("File not found or not a regular file: " + filePath);
        }
        String content = new String(Files.readAllBytes(path), StandardCharsets.UTF_8);
        return normalize(content);
    }

    /**
     * Normalizes the given text: lowercase, keep only a-z, 0-9, and spaces.
     * All other characters are replaced with spaces.
     *
     * @param text raw text to normalize
     * @return normalized text
     */
    private String normalize(String text) {
        if (text == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 'a' && c <= 'z') {
                sb.append(c);
            } else if (c >= 'A' && c <= 'Z') {
                sb.append(Character.toLowerCase(c));
            } else if (c >= '0' && c <= '9') {
                sb.append(c);
            } else if (c == ' ' || c == '\t' || c == '\n' || c == '\r') {
                sb.append(' ');
            } else {
                sb.append(' ');
            }
        }
        return sb.toString();
    }
}
