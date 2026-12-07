<div align="center">

# CentsibleSpends

*Spend smarter. Save better.*

**WIX1002 · Fundamentals of Programming Hackathon**  
Team Coders | Track 8 — Fintech & Personal Finance

![Java](https://img.shields.io/badge/Java-25-E76F00?style=flat-square)
![JavaScript](https://img.shields.io/badge/JavaScript-F7DF1E?style=flat-square&logo=javascript&logoColor=black)
![Chrome](https://img.shields.io/badge/Chrome-Extension-4285F4?style=flat-square&logo=googlechrome&logoColor=white)
![ILMU](https://img.shields.io/badge/Powered_by-ILMU_AI-256B54?style=flat-square)
![Status](https://img.shields.io/badge/Status-In_Development-yellow?style=flat-square)

[About](#about) · [Getting Started](#getting-started) · [Team](#team) · [Contributing](#contributing)

</div>

---

## About

University life comes with a lot of financial decisions, and keeping
track of spending isn't always easy.

CentsibleSpends is a personal finance assistant designed for university
students. Rather than simply tracking expenses, we aim to help students
understand their spending habits and consider the financial impact of
a purchase before completing it.

The project combines a Java backend, a financial dashboard and a
Chrome extension, with ILMU AI providing personalised explanations
based on financial calculations performed by Java.

### What we're building

- Personal financial dashboard
- Expense tracking and savings goals
- Adaptive spending behaviour analysis
- Predictive affordability calculations
- Real-time checkout warnings through a Chrome extension
- Personalised financial guidance using ILMU AI

The project contributes towards SDG 4 (Quality Education) and
SDG 12 (Responsible Consumption and Production).

---

## Team

**Team Coders**

| Name | Branch |
| :--- | :--- |
| Reynard Marsleiter Supriyanto | `rey` |
| Hafsa Zahid | `hafsa` |
| Muhammad Aimin Farihin Bin A'rif | `farihin` |
| Kefin Ramadhan Yuswandhi | `kefin` |

The `main` branch contains our shared working version.
Each member should develop on their respective branch.

---

## Getting Started

### 1. Requirements

Make sure you have the following installed:

- Java JDK 25
- Visual Studio Code
- Extension Pack for Java (VS Code)
- Git
- Google Chrome

You can check whether Java and Git are installed by running:

```powershell
java -version
javac -version
git --version
```

### 2. Clone the repository

If you've already cloned the repository, skip this step and
open your existing project folder in VS Code.

```powershell
git clone https://github.com/reyfrommars/WIX1002-FOP-HACKATHON.git
cd WIX1002-FOP-HACKATHON
code .
```

Make sure you're signed in to a GitHub account that has access
to the private repository.

### 3. Switch to your branch

Open the PowerShell terminal in VS Code.

```powershell
git fetch --prune origin
git branch -a
```

Switch to your respective branch:

| Member | Command |
| :--- | :--- |
| Reynard | `git switch rey` |
| Hafsa | `git switch hafsa` |
| Farihin | `git switch farihin` |
| Kefin | `git switch kefin` |

Check your current branch:

```powershell
git branch --show-current
```

If your local branch still ends with `-dev`, let Reynard know
before making any changes to it.

### 4. Get the latest updates

Before starting any work, check that you have no unsaved
or uncommitted changes.

```powershell
git status
git pull origin main
```

This brings the latest shared updates into your own branch.

If Git asks you to specify how to reconcile divergent branches,
run the following once:

```powershell
git config pull.rebase false
git pull origin main
```

---

## Running the Project

### Website

From the root directory of the project, run:

```powershell
java src/WebServer.java
```

Once the server starts, open the following address in Chrome:

**http://localhost:8080/**

Click `Test Java Connection` to check whether the website
is communicating with the backend.

You should receive:

```
CentsibleSpends backend is working!
```

Keep the terminal running while using the website.

To stop the server, press `Ctrl + C`.

If you've made changes to the Java backend, restart the server.
For changes to the current HTML page, simply refresh Chrome.

### Chrome Extension

1. Open Google Chrome.
2. Go to `chrome://extensions/`.
3. Enable **Developer mode**.
4. Select **Load unpacked**.
5. Select the `extension` folder inside the repository.
6. Pin CentsibleSpends to your Chrome toolbar.
7. Open the extension and test the Java connection.

The Java server must be running for the extension to communicate
with the backend.

Whenever extension files are modified, reload the extension
from the Chrome extensions page.

---

## Project Structure

```text
WIX1002-FOP-HACKATHON/
│
├── src/
│   ├── Main.java
│   └── WebServer.java
│
├── website/
│   └── index.html
│
├── extension/
│   ├── manifest.json
│   ├── popup.html
│   └── popup.js
│
├── demo-store/
├── data/
├── reports/
│
├── .gitignore
├── config.example.txt
└── README.md
```

| Directory | Description |
| :--- | :--- |
| `src/` | Java backend, calculations and financial logic |
| `website/` | Financial onboarding and dashboard |
| `extension/` | Chrome extension and checkout detection |
| `demo-store/` | Simulated shopping environment for testing |
| `data/` | Local financial records |
| `reports/` | Generated financial reports |

The structure will expand as development progresses.
Empty directories may not appear on GitHub until they contain files.

---

## Contributing

### Before working

Always check your current branch and pull the latest shared updates.

```powershell
git branch --show-current
git status
git pull origin main
```

### After working

Review your changes:

```powershell
git status
```

Save and commit your work:

```powershell
git add .
git commit -m "Describe what you changed"
```

Push your changes to your respective branch:

| Member | Command |
| :--- | :--- |
| Reynard | `git push origin rey` |
| Hafsa | `git push origin hafsa` |
| Farihin | `git push origin farihin` |
| Kefin | `git push origin kefin` |

### A few things to keep in mind

- Work on your own branch, not directly on `main`.
- Test your code before pushing.
- Let the team know before modifying shared methods or classes.
- Write commit messages that describe what you changed.
- Discuss merge conflicts rather than overwriting someone else's work.
- Do not force push.
- Inform the team before merging into `main`.

---

## API Keys & Privacy

The ILMU API key should be stored locally in `config.txt`.

Do not commit this file or share API keys through GitHub.
Use `config.example.txt` as a reference instead.

Personal financial records, transaction screenshots and AI logs
must not be uploaded to the repository.

Use fictional financial data when developing and testing.

---

## Development Progress

### Foundation

- [x] GitHub repository and development branches
- [x] Java development environment
- [x] Initial ILMU Playground testing
- [x] Java web server
- [x] Website and backend connection
- [x] Chrome extension and backend connection

### Core Features

- [ ] Java class architecture
- [ ] Financial onboarding
- [ ] Expense and income management
- [ ] Savings goals
- [ ] Financial dashboard
- [ ] Spending behaviour analysis
- [ ] Predictive affordability calculations
- [ ] File handling and report generation

### Integration

- [ ] ILMU API integration
- [ ] Screenshot-based financial onboarding
- [ ] Checkout detection
- [ ] Personalised purchase warnings
- [ ] End-to-end testing
- [ ] Documentation and final submission

---

<div align="center">

**CentsibleSpends**

Built by Team Coders  
Universiti Malaya · WIX1002 · 2026/2027

*Small decisions. Better financial habits.*

</div>
