# Project Vault — Rahie Datta

[![Live Portfolio](https://shields.io)](https://github.io)
[![GitHub](https://shields.io)](https://github.com)

A centralized repository of software engineering, data validation, and systems programming projects developed during my Bachelor of Computer Science (Minor in Mathematics) at Carleton University.

---

## Featured Projects

### 1. [CFIA Recall Search and Risk Analyzer](./1-CFIA_Recall_Analyzer/cfia-java-analyzer)
* **Tech Stack:** Java 17+ (`java.io.*`, `java.util.*` — zero external dependencies), CSV Data Parsing, CLI
* **Overview:** A standalone console application built to ingest and validate 2,595+ Canadian Food Inspection Agency (CFIA) recall records, rank top risks by province, and compute statistical severity summaries.
* **Key Engineering Highlights:**
  * Built a custom CSV parsing engine (`RecallParser`) using `try-with-resources` that safely handles quoted commas and malformed spreadsheet fields.
  * Designed a weighted risk-scoring model (`RecallNotice`) and analytical engine (`RiskEngine`) to compute provincial top-K risk rankings, mean severity, standard deviation, and category distributions.

### 2. [Professional Portfolio & Telecommunications Database](./0-rah3.github.io)
* **Live Site:** [rah3.github.io/project-vault/](https://github.io)
* **Tech Stack:** Node.js, Express, Modular JavaScript (ES Modules), SQLite, SQL, HTML/CSS, GitHub Actions
* **Overview:** Full-stack web portfolio showcasing systems programming (Linux/Bash), reproducible SQLite telecommunications call-routing workflows, and automated CI/CD deployment via GitHub Actions.

---

## Repository Structure

```text
project-vault/
├── .github/                  # Automated GitHub Pages CI/CD & Dependabot configuration
├── 0-rah3.github.io/         # Portfolio web application & SQLite database project
└── 1-CFIA_Recall_Analyzer/   # Java 17+ CFIA recall parser and statistical risk engine
```

---

## Contact

* **Author:** Rahie Datta (Ottawa, ON)
* **Portfolio:** [https://rah3.github.io/project-vault/](https://rah3.github.io/project-vault/)