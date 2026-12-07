<div align="center">

<img src="assets/readme/hero.png" alt="CentsibleSpends — Know before you spend. Learn, Predict, Evaluate." width="100%">

WIX1002 · Fundamentals of Programming Hackathon · 2026/2027

[Overview](#overview) · [How it works](#how-it-works) · [Setup](#getting-started) · [Contributing](#contributing) · [Team](#team)

</div>

## Overview

Having enough money to buy something doesn't always mean you can afford it. As students, we all spend differently: some of us spend most of our allowance in the first week, while others spend more towards the end of the month.

We're building **CentsibleSpends** to account for those differences. It learns from recorded expenses, builds an individual spending profile and forecasts upcoming expenses. At a supported online checkout, it uses these estimates to assess the proposed purchase on a 0–100 affordability scale, with an explanation from ILMU AI.

The aim is to help students understand the impact of a purchase before they make it, not to decide for them.

## Adaptive spending intelligence

![Two students with the same RM800 balance and RM200 proposed purchase have different projected financial outcomes based on their spending habits.](assets/readme/spending-patterns.png)

Having the same amount of money does not necessarily mean having the same spending capacity.

Both students have **RM800 remaining** and are considering the same **RM200 purchase**. However, their spending habits result in different forecasts.

| | Student A | Student B |
| :--- | ---: | ---: |
| Current balance | RM800 | RM800 |
| Predicted upcoming expenses | −RM200 | −RM750 |
| Proposed purchase | −RM200 | −RM200 |
| **Projected month-end balance** | **RM400** | **−RM150** |

Student A is expected to remain within budget, while Student B risks overspending.

**Same balance. Same purchase. Different predicted affordability.**

CentsibleSpends is designed to learn from recorded expenses, identify individual spending patterns and refine its predictions as more financial records become available.

The initial spending profile is based on a questionnaire. As sufficient historical data becomes available, Java will update its predictions using a weighted-average approach that prioritises recent spending.

*Illustrative example using fictional data. Weeks 1–2 represent recorded expenses, while Weeks 3–4 represent predicted expenses. The proposed purchase is additional.*

## Predictive checkout scoring

![Concept checkout card: RM199 headphones, RM250 available budget, RM51 remaining, RM300 protected savings, illustrative score 20 out of 100.](assets/readme/checkout-score.png)

Java calculates the score using available funds, protected savings, financial commitments, forecast expenses and the proposed purchase amount. ILMU explains the calculated results and potential risks; it does not invent the score.

*Both illustrations use fictional data. The 20/100 score is a preliminary budget-only example, not the final predictive formula or a live application screenshot.*

## How it works

```mermaid
flowchart TD
    A[Financial onboarding] --> B[Spending behaviour profile]
    B --> C[Expense forecast]
    C --> D[Java affordability calculator]
    A --> D
    E[Checkout amount] --> D
    D --> F[Affordability score]
    F --> G[ILMU explanation]
    F --> H[Chrome extension]
    G --> H
    H --> I[Student decision]
    I --> J[Confirmed expense records]
    J --> B
    style B fill:#244d40,stroke:#568b76,color:#ffffff
    style C fill:#244d40,stroke:#568b76,color:#ffffff
    style F fill:#244d40,stroke:#568b76,color:#ffffff
```

The adaptive component updates Java's financial estimates; we are not retraining the ILMU language model. The student retains the final purchasing decision. Only confirmed purchases and other recorded expenses enter the learning cycle.

<details>
<summary><b>Supporting features</b></summary>

- Financial onboarding and spending questionnaire
- Personal dashboard, income and expense management
- Savings goal protection and local financial reports
- Optional screenshot-assisted data entry, with user confirmation
- Manual purchase evaluation and a simulated checkout for testing
- Java-based score and warning fallback when ILMU is unavailable
- Scanner-based console menu sharing the same financial logic

</details>

<details>
<summary><b>Technology and sustainability</b></summary>

| Component | Technology |
| --- | --- |
| Financial logic and forecasting | Java 25 |
| Backend | Java HTTP Server |
| Website | HTML, CSS, JavaScript |
| Extension | Chrome Manifest V3 |
| AI explanations | ILMU API via AIHelper |
| Data and reports | Local text files |
| Collaboration | Git & GitHub |

**SDG 4 — Quality Education:** promoting financial literacy.  
**SDG 12 — Responsible Consumption and Production:** encouraging thoughtful spending decisions.

</details>

## Getting started

> **Development status:** The website, Java server and Chrome extension have been connected. Financial features, forecasting and ILMU API integration are still planned or under development.

### 1. Install the tools

Java JDK 25, Git, Visual Studio Code (with Extension Pack for Java), and Google Chrome. Check your installation in PowerShell:

```powershell
java -version
javac -version
git --version
```

### 2. Clone the repository

Skip this if you've already cloned the project. Make sure your GitHub account has access to the private repository.

```powershell
git clone https://github.com/reyfrommars/WIX1002-FOP-HACKATHON.git
cd WIX1002-FOP-HACKATHON
code .
```

### 3. Switch to your branch

```powershell
git fetch --prune origin
git branch -a
```

| Member | Command |
| --- | --- |
| Reynard | `git switch rey` |
| Hafsa | `git switch hafsa` |
| Farihin | `git switch farihin` |
| Kefin | `git switch kefin` |

If your local branch still ends with `-dev`, check with Reynard before renaming or deleting anything. Press `q` if the branch listing opens in a pager.

Once you're on your own branch and your working tree is clean:

```powershell
git branch --show-current
git status
git pull origin main
```

<details>
<summary>Git asks how to reconcile divergent branches?</summary>

Use merging as the default in this repository:

```powershell
git config pull.rebase false
git pull origin main
```

If you encounter conflicts, coordinate with the team before resolving them.

</details>

## Running the application

### Website

In PowerShell, from the repository root:

```powershell
java src/WebServer.java
```

Open **[localhost:8080](http://localhost:8080/)** in Chrome and click **Test Java Connection**. You should see:

```text
CentsibleSpends backend is working!
```

Keep the server running. Press `Ctrl + C` to stop it. Restart after Java changes; refresh the browser after changing the current HTML page. The startup command may change as Java classes are integrated.

### Chrome extension

1. Open `chrome://extensions/` and enable Developer mode.
2. Click **Load unpacked** and select the repository's `extension` folder.
3. Pin CentsibleSpends, open its popup and click **Test Java Connection**.
4. Reload the extension when its files change.

The Java backend must be running locally. No public hosting or Chrome Web Store publication is needed for this development version.

<details>
<summary><b>Project directory</b></summary>

```text
WIX1002-FOP-HACKATHON/
├── src/                 Java backend
│   ├── Main.java
│   └── WebServer.java
├── website/             Onboarding and dashboard
├── extension/           Chrome extension
├── demo-store/          Checkout testing
├── data/                Local financial records
├── reports/             Generated reports
├── assets/readme/       README graphics
├── .gitignore
├── config.example.txt
└── README.md
```

Empty directories may not appear after cloning; Git does not track empty folders.

</details>

## Contributing

Work on your assigned branch, not `main`. Before starting, save or commit existing changes and confirm that your working tree is clean:

```powershell
git branch --show-current
git status
git pull origin main
```

After making and testing your changes:

```powershell
git status
git diff
git add .
git diff --cached
```

Review the staged files for secrets or private data before committing:

```powershell
git commit -m "Describe your changes"
```

Push to your own branch:

| Member | Command |
| --- | --- |
| Reynard | `git push origin rey` |
| Hafsa | `git push origin hafsa` |
| Farihin | `git push origin farihin` |
| Kefin | `git push origin kefin` |

Discuss shared class and method changes before editing them. Coordinate merges into `main`, and never force push or overwrite another member's work.

## Development roadmap

### Implemented

- [x] GitHub setup and Java environment
- [x] Java HTTP server foundation
- [x] Four-stage financial onboarding interface
- [x] Multiple savings goals interface
- [x] Spending behaviour questionnaire
- [x] Financial dashboard
- [x] Expense recording interface
- [x] Universal checkout detection prototype
- [x] Automatic checkout amount extraction
- [x] Checkout assessment overlay
- [x] Chrome extension-to-Java communication
- [x] Java checkout amount validation
- [x] Initial ILMU Playground testing

### In development

- [ ] Java financial management classes
- [ ] Adaptive spending profiles and expense forecasting
- [ ] Affordability scoring algorithm
- [ ] Affordability score visualisation
- [ ] Permanent financial data storage
- [ ] Scanner-based console menu
- [ ] ILMU API integration and personalised explanations
- [ ] Financial reports
- [ ] Complete frontend-to-backend integration

### Planned enhancements

- [ ] AI-assisted checkout amount detection
- [ ] Manual assessment through the extension popup
- [ ] Screenshot-assisted financial onboarding
- [ ] International currency support
- [ ] Expanded cross-website compatibility

### Final delivery

- [ ] End-to-end testing
- [ ] Rubric compliance verification
- [ ] Project report and UML diagram
- [ ] Demonstration video
- [ ] Final submission

<details>
<summary><b>Privacy and API security</b></summary>

Keep the ILMU API key in local `config.txt` (see `config.example.txt`). Never commit credentials, real financial records, screenshots or private AI logs. Use fictional data for development. Financial records are intended to stay local; send only necessary information to ILMU with user consent. The application does not access bank accounts or execute transactions.

</details>

<details>
<summary><b>Limitations</b></summary>

This is a student-developed prototype. Forecasts depend on the quality and completeness of the provided data. Unexpected expenses and changes in spending habits can affect results. New users start with estimated profiles, and checkout support is limited to selected pages or manual entry. The score is not a credit score or a validated professional financial assessment.

</details>

## Team

**Team Coders · Universiti Malaya · Track 08 — Fintech & Personal Finance**

| Member | Branch |
| --- | --- |
| Reynard Marsleiter Supriyanto | `rey` |
| Hafsa Zahid | `hafsa` |
| Muhammad Aimin Farihin Bin A'rif | `farihin` |
| Kefin Ramadhan Yuswandhi | `kefin` |

---

<div align="center">

**CentsibleSpends.** · Know before you spend.

</div>
