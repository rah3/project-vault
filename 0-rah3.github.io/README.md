# Personal Portfolio & Project Vault (`rah3.github.io`)

![Live Site](https://shields.io) ![License: MIT](https://shields.io) ![Node.js](https://shields.io)

A full-stack portfolio and project vault showcasing automated data pipelines, structured validation workflows, database engineering, and lightweight web applications. Designed with a modular, framework-free architecture for high reliability, deterministic behavior, and seamless static deployment.

* **Live Portfolio:** [rah3.github.io/project-vault](https://rah3.github.io/project-vault/)
* **Source Repository:** [github.com/rah3/project-vault](https://github.com/rah3/project-vault/tree/main/0-rah3.github.io)

---

## About

I am a fourth-year Computer Science student at **Carleton University** pursuing a Bachelor of Computer Science (BCS) with a Minor in Mathematics (Expected Graduation: 2027). 

My technical focus centers on building reliable, data-driven software systems:
* **Data Pipelines & Validation:** Automated data ingestion, query optimization, and structured data validation (JSON, YAML, SQL).
* **Database Design & Engineering:** Relational schema modeling, referential integrity, and deterministic query execution.
* **Backend & Systems:** Linux/Unix environments, Bash scripting, Node.js/Express APIs, and process management.
* **Software Engineering:** Modular architecture, reproducible build workflows, and comprehensive technical documentation (LaTeX/Markdown).

---

## Technology Stack

The project uses a decoupled architecture: Node.js and Express provide a local development and testing environment, while production assets are optimized for zero-overhead static delivery via GitHub Pages.

### Frontend
* **HTML5 & CSS3:** Semantic markup and responsive, accessible custom styling.
* **JavaScript (ES6+ Modules):** Modular, framework-free client-side logic for fast load times and clean maintainability.

### Backend, Data & Tooling
* **Node.js & Express:** Local development server (`server.js`) and static asset routing.
* **Documentation & Reporting:** LaTeX (`README.tex`, `DB.tex`) and Markdown for automated, publication-grade technical documentation.
* **Version Control & CI/CD:** Git and GitHub Pages for automated static deployment.

---

## Architectural Style

The frontend follows a **modular component pattern** and functional composition, isolating UI behaviors into independent, testable ES modules without third-party framework bloat.

### Core Modules
* `App.js`: Initializes the application lifecycle using a lightweight factory pattern (`createApp().init()`).
* `Navigation.js`: Manages mobile-responsive navigation states and layout transitions.
* `ScrollSpy.js`: Tracks viewport scroll position to dynamically highlight active sections.
* `EmailClipboard.js`: Provides one-click email copying with accessible user feedback.

---

## Key Features

* **Responsive, Accessible UI:** Mobile-first layout engineered for readability and cross-device compatibility.
* **Zero-Framework Footprint:** Pure ES Modules and custom CSS ensure instant page loads and minimal attack surface.
* **Integrated Project Vault:** Directly houses source code, database schemas, and compiled LaTeX technical reports (`DB.pdf`, `README.pdf`).
* **Local Express Environment:** Mirrors production static behavior locally for rapid iteration and testing.

---

## Project Structure

```text
0-rah3.github.io/
├── COMP3005_Telecommunications_Database/   # SQLite database & routing scripts
├── images/                                 # Portfolio visual assets & logos
├── js/                                     # Modular frontend ES scripts
│   ├── App.js                              # Core application factory
│   ├── Navigation.js                       # Mobile menu & nav controller
│   ├── ScrollSpy.js                        # Active section tracker
│   └── EmailClipboard.js                   # Clipboard utility
├── index.html                              # Main portfolio entry point
├── style.css                               # Global stylesheet
├── server.js                               # Express local development server
├── package.json                            # Node.js dependencies and scripts
├── README.md                               # Repository documentation
└── README.tex / README.pdf                 # Compiled LaTeX documentation
```

---

## Featured Projects

### 1. Telecommunications Switching Database (`COMP 3005`)
* **Technologies:** SQLite, SQL, Python/Bash Automation
* **Overview:** Designed and implemented a relational database modeling complex call-routing and trunk-selection logic. Built reproducible database generation, assembly, and validation workflows to enforce data integrity and deterministic routing behavior.

### 2. Automated Regulatory Data & Validation Workflows
* **Technologies:** Python, JSON, YAML, SQL
* **Overview:** Engineered structured data pipelines and automated validation routines to process, verify, and standardize complex datasets while minimizing manual error.

### 3. Linux Systems & Shell Development (`COMP 3000`)
* **Technologies:** C, Linux/Unix, Bash, SSH
* **Overview:** Implemented low-level OS primitives, process lifecycle management (`fork`, `execve`), environment variable handling, and remote system administration workflows.

---

## Local Development

1. **Clone the repository and navigate to the project directory:**
   ```bash
   git clone https://github.com
   cd project-vault/0-rah3.github.io
   ```

2. **Install dependencies:**
   ```bash
   npm install
   ```

3. **Start the local development server:**
   ```bash
   npm run dev
   ```
   *(Or run `npm start` for standard execution.)*

4. **View locally:** Open `http://localhost:3000` in your browser.

---

## Deployment

This project uses a **decoupled deployment model**:
* **Production:** Static assets (`index.html`, `style.css`, `js/`, `images/`) are served directly via **GitHub Pages**.
* **Development:** `server.js` runs strictly in local environments to simulate static hosting and test routing.

---

## Author

**Rahie Datta**  
Bachelor of Computer Science (Honours), Minor in Mathematics — Carleton University (Class of 2027)  
* **Portfolio:** [rah3.github.io/project-vault](https://rah3.github.io/project-vault/)  
* **GitHub:** [github.com/rah3](https://github.com/rah3)  
* **LinkedIn:** [://linkedin.com](https://www.://linkedin.com)
