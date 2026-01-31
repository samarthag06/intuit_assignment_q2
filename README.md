# Text Document Analyzer — Assignment 2

A complete Java SE application that analyzes a plain text document and generates a word frequency statistics report.

---

## Requirements

- **Java SE** (Java 8 or higher; no external libraries required)

---

## Project Structure

```
intuit/
├── Main.java           # Entry point and driver
├── TextReader.java     # File reading and text normalization
├── WordCounter.java    # Tokenization, filtering, frequency counting
├── StatisticsReport.java  # Statistics computation and report export
├── sample_input.txt    # Sample input file (500+ words)
├── report.txt          # Generated report (created when you run)
└── README.md           # This file
```

---

## How to Compile

From the project directory (e.g. `intuit`):

```bash
javac Main.java TextReader.java WordCounter.java StatisticsReport.java
```

Or compile all Java files:

```bash
javac *.java
```

---

## How to Run

**Using default input and output files** (`sample_input.txt` → `report.txt`):

```bash
java Main
```

**With custom input file:**

```bash
java Main my_document.txt
```

**With custom input and output files:**

```bash
java Main my_document.txt my_report.txt
```

**With custom input, output, and prefix for "words starting with":**

```bash
java Main my_document.txt my_report.txt pro
```

---

## Example Console Output

When you run `java Main` (or `java Main sample_input.txt report.txt pro`), you should see output similar to:

```
Reading and normalizing: sample_input.txt
Processing text...

--- Top 10 Most Frequent Words ---
1. technology : 12
2. world : 8
3. more : 7
4. from : 6
5. new : 6
6. people : 6
7. research : 5
8. data : 5
9. cities : 4
10. digital : 4

--- Words Starting With "pro" ---
  progress (4)
  promise (2)
  protect (2)
  protection (1)
  providers (1)

Exporting report to: report.txt
Done.
```

(Exact numbers depend on the input file.)

---

## Generated Report File Format

After running, `report.txt` (or your chosen output path) will contain a complete report like:

```
==================================================
         TEXT DOCUMENT ANALYSIS REPORT
==================================================

--- Summary Statistics ---
Total valid word count: 542
Unique word count: 312
Average word length: 5.82
Longest word: democratization
Most frequent word: "technology" (count: 12)

==================================================
```

---

## Specification Summary

| Component        | Responsibility |
|-----------------|----------------|
| **TextReader**  | Read file; normalize (lowercase, remove punctuation, keep a–z, 0–9, spaces). |
| **WordCounter** | Tokenize by whitespace; ignore empty tokens and words &lt; 3 chars; exclude stop words; count frequencies; provide top N and words by prefix. |
| **StatisticsReport** | Compute total/unique word count, average word length, longest word, most frequent word; export report to file. |
| **Main**        | Read input file, process text, print top 10 and prefix matches, export report. |

Stop words (excluded from counts):  
`the, and, is, at, which, on, a, an, as, are, was, were, been, be, have, has, had, do, does, did`

---

## File I/O and Errors

- Missing or invalid input file: the program prints an error message and exits with code 1.
- Invalid output path: an `IOException` is thrown and printed; the program exits with code 1.
- Empty or non-existent input: the program still runs; the report shows "No words to analyze" and the output file is written.

---

## Testing

1. Compile: `javac *.java`
2. Run with sample: `java Main sample_input.txt report.txt pro`
3. Check console for top 10 words and words starting with `pro`.
4. Open `report.txt` and verify summary statistics and format.

You can replace `sample_input.txt` with any plain text file and change the output path or prefix as needed.

---

## Sample Output Report Content

After running `java Main sample_input.txt report.txt pro`, the file `report.txt` will be complete and directly usable. Example content (numbers depend on your input):

```
==================================================
         TEXT DOCUMENT ANALYSIS REPORT
==================================================

--- Summary Statistics ---
Total valid word count: 542
Unique word count: 312
Average word length: 5.82
Longest word: democratization
Most frequent word: "technology" (count: 12)

==================================================
```

---

## Prerequisites

- **Java SE 8 or higher** installed and available on your PATH.
- To verify: run `java -version` and `javac -version` in a terminal.
