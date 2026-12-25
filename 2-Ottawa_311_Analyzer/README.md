# Ottawa 311 Analyzer
I built a Python console application that reads City of Ottawa 311 service requests from a CSV file and groups the requests by ward. I used built-in Python libraries only. I used `csv` and `collections` and `math` with no external dependencies.

## Project Structure

```text
2-Ottawa_311_Analyzer/
├── ottawa-311-analyzer/
│   ├── ottawa_311.csv
│   ├── ottawa_analyzer.py
│   └── out.txt
├── specs/
│   ├── Ottawa_311_Service_Request_Analyzer_Specification.pdf
│   └── Ottawa_311_Service_Request_Analyzer_Specification.tex
└── README.md
```

## Prerequisites

* Python 3 installed, with `py` available on your `PATH`.
* A 311 service request dataset saved as `ottawa-311-analyzer/ottawa_311.csv`.
* The CSV file must have `Date` and `Ward` and `Category` and `DaysToClose` columns.

## Build and Run (PowerShell)

Run the commands from the `2-Ottawa_311_Analyzer` directory. Move into the `ottawa-311-analyzer` directory first so the relative file path resolves to `ottawa_311.csv`.

```powershell
cd ottawa-311-analyzer
py ottawa_analyzer.py
```

## Features

* **CSV Parsing:** I used `csv.DictReader` to read the service requests from `ottawa_311.csv`.
* **Ward Grouping:** I grouped each request by Ottawa ward and counted the requests in each ward.
* **Resolution Times:** I calculated the average resolution time for each ward and for the full dataset.
* **Delay Check:** I calculated the mean and standard deviation and flagged requests that took longer than the mean plus one standard deviation.

## Trials Taken
I tested the application with the sample dataset and fixed one CSV header error before reaching clean output. On the first run, Python raised a `KeyError` for `DaysToClose` because the CSV header did not match the name used in the code. I fixed the CSV header and made the code ignore header case and spaces and underscores. After that fix, the summary printed cleanly.

## Sample Output
Below is a sample run on the sample dataset of 8 Ottawa 311 service requests.

```plaintext
=== Ottawa 311 Service Analyzer (N = 8) ===
Avg Resolution: 5.9 days | Std Dev: 5.6 days

Ward: Barrhaven West (3 requests, Avg: 7.0 days)
  - Pothole Repair: 4 days
  - Water Main Inspection: 12 days [DELAY ANOMALY]
  - Park Maintenance: 5 days
Ward: Kanata North (1 requests, Avg: 2.0 days)
  - Streetlight Outage: 2 days
Ward: Rideau-Vanier (1 requests, Avg: 1.0 days)
  - Missed Garbage Collection: 1 days
Ward: Orleans South (1 requests, Avg: 18.0 days)
  - Tree Pruning: 18 days [DELAY ANOMALY]
Ward: Somerset (1 requests, Avg: 3.0 days)
  - Traffic Signal Timing: 3 days
Ward: Kanata South (1 requests, Avg: 2.0 days)
  - Snow/Ice Clearing: 2 days
```
