# CFIA Recall Search and Risk Analyzer
I built a standard Java console application that parses Canadian Food Inspection Agency (CFIA) recall records from a CSV file, ranks top risks by province, and computes summary statistics. For this project, I only used standard libraries like `java.io.*` and `java.util.*` with no external dependencies in Java 17+.

## Project Structure

```text
cfia-java-analyzer/
├── data/
│   └── cfia_recalls.csv
├── src/
│   ├── RecallNotice.java
│   ├── RecallParser.java
│   ├── RiskEngine.java
│   └── Main.java
└── README.md

```

## Prerequisites

* Java 17 or later installed, with `javac` and `java` available on your `PATH`.
* A CFIA recall dataset saved in `data/cfia_recalls.csv`.

## Build and Run (PowerShell)

Run all commands from the `cfia-java-analyzer` directory so relative file paths resolve to `data/cfia_recalls.csv`.

1. Compile the source files into `bin`.

```powershell
javac -d bin src/*.java

```

2. Run the application.

```powershell
java -cp bin Main

```

## Features

* **CSV Parsing Engine (`RecallParser`):** I built this class to read `data/cfia_recalls.csv` with `try-with-resources` and split fields while respecting quoted commas in the spreadsheet columns.
* **Risk Model (`RecallNotice`):** I designed this model to store recall attributes and assign numeric severity weights for ranking.
* **Risk Analysis (`RiskEngine`):** I implemented province lookups, top-K risk ranking, mean severity score, standard deviation, and category distribution here.
* **Interactive Command-Line Interface (a.k.a CLI, `Main`):** I wrote a menu loop that lets you run province risk queries, view statistical summaries, and exit the program.

## Trials Taken
I tested the command-line interface (CLI) against the full CFIA dataset and resolved two string formatting exceptions before reaching clean output. On the first run, passing a `double` value to a `%d` placeholder triggered an `IllegalFormatConversionException`. On the second run, a literal line break inside a format string caused an `UnknownFormatConversionException`. After fixing the format specifiers, the summary printed cleanly on the third run.

## Sample Output
Below is a sample command-line interface (CLI) session running on a dataset of 2,595 CFIA recall records.

```plaintext
- B2024CSIL06501            :    3 (0.1%)
- B2024CSIL06500            :    3 (0.1%)
- B2022MSIL07263            :    3 (0.1%)
- B2022QSIL03732            :    3 (0.1%)
- B2022MSIL07266            :    3 (0.1%)
- B2022MSIL07265            :    3 (0.1%)
- B2022MSIL07264            :    3 (0.1%)
- B2023TSIL06271            :    3 (0.1%)
...

1. Top Risks by Province | 2. Statistical Summary | 3. Exit
Select option: 3
PS C:\Users\CURahie\Documents\General\project-vault\1-CFIA_Recall_Analyzer\cfia-java-analyzer> 
```
