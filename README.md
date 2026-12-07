<div align="center">

<img src="assets/readme/hero.png" alt="CentsibleSpends — Know before you spend. Learn, Predict, Evaluate." width="100%">

WIX1002 · Fundamentals of Programming Hackathon · 2026/2027

[Overview](#overview) · [Core features](#core-features) · [How it works](#how-it-works) · [Setup](#getting-started) · [Contributing](#contributing) · [Team](#team)

</div>

## Overview

**CentsibleSpends is an adaptive personal finance system for students.** It brings income, expenses, savings goals and spending habits into one dashboard. The question it aims to answer is simple: after setting money aside for commitments and savings, how much will I have left at the end of the month?

The website is the starting point for day-to-day money management. As students record expenses, the planned forecasting engine will update their outlook and flag a likely shortfall even when they are not shopping. Students considering a purchase will also be able to check its effect by entering a price on the website or using the Chrome extension at a supported checkout.

## Core features

| Feature | Prototype today | Planned capability |
| --- | --- | --- |
| Onboarding and dashboard | Four-stage onboarding, a spending questionnaire and a financial dashboard | Use saved financial records to keep the dashboard current. |
| Income and expenses | Expense recording interface | Record income and expenses locally and update the available balance. |
| Savings protection | Interface for setting multiple savings goals | Reserve savings and commitments before calculating spendable funds. |
| Adaptive spending profiles | Questionnaire captures initial spending habits | Refine each profile from recorded expenses, giving more weight to recent patterns. |
| Forecasts and warnings | December example below illustrates the forecast | Update the month-end projection as records change and warn of a possible shortfall directly on the dashboard. |
| Affordability checks | Extension detects supported checkouts, extracts the amount and displays an overlay. Java validates the amount. | Score a proposed purchase from 0–100 using either a manually entered website price or a checkout amount. A simulated checkout supports the planned testing workflow. |
| ILMU explanations | Initial ILMU Playground testing | Explain the Java result in everyday language. Keep the Java score and warning available if ILMU is unavailable. |
| Local reports and console | In development | Generate reports from local records and offer a Scanner-based menu using the same Java financial logic. |

## Adaptive spending intelligence

![December timeline: Student A starts with RM1,600 and spends RM800; Student B starts with RM1,050 and spends RM250. Both have RM800 on 16 December. Forecast expenses are RM200 and RM750. After an additional RM200 purchase, their projected month-end balances are RM400 and −RM150.](assets/readme/spending-patterns.png)

The example follows two students through December, from their starting money to a proposed purchase on 16 December.

| December timeline | Student A | Student B |
| :--- | ---: | ---: |
| Starting money (1 Dec) | RM1,600 | RM1,050 |
| Actual expenses (1–15 Dec) | −RM800 | −RM250 |
| **Current balance (16 Dec)** | **RM800** | **RM800** |
| Forecast expenses (16–31 Dec) | −RM200 | −RM750 |
| Projected balance without purchase | RM600 | RM50 |
| Proposed headphones (16 Dec) | −RM200 | −RM200 |
| **Projected balance after purchase (31 Dec)** | **RM400** | **−RM150** |

**Learn → Predict → Evaluate.** Student A typically spends more early in the month, while Student B spends more towards the end. CentsibleSpends is designed to learn these patterns from recorded expenses and use them to forecast upcoming expenses. Despite having the same current balance, the two students face different financial consequences from the same purchase.

This fictional example assumes no additional income or separately reserved funds. First-half expenses have already been deducted from the starting money; the proposed purchase is not included in forecast expenses. Forecasts are illustrative estimates based on previously learned habits.

The initial profile comes from a questionnaire and available financial records. With sufficient dated historical data, Java is designed to refine forecasts using a weighted-average approach that gives more importance to recent spending. The illustration follows one calendar month; learning can use records from multiple months.

## Predictive checkout scoring

![Concept checkout card: RM199 headphones, RM250 available budget, RM51 remaining, RM300 protected savings, illustrative score 20 out of 100.](assets/readme/checkout-score.png)

The planned Java calculator will score the purchase using available funds, protected savings, financial commitments, forecast expenses and the proposed purchase amount. ILMU will explain the Java result and the factors behind it.

*Both illustrations use fictional data. The 20/100 score is a preliminary budget-only example, not the final predictive formula or a live application screenshot.*

## How it works

The diagram shows the intended workflow. A new financial record updates the forecast whether or not the student checks a price.

```mermaid
flowchart TD
    A[Onboarding and spending questionnaire] --> B[Initial spending profile]
    A --> C[Balance, commitments and savings goals]
    D[Record income or confirm an expense] --> C
    D -->|Recorded expenses| B
    B --> E[Forecast upcoming expenses]
    C --> F[Project month-end balance]
    E --> F
    F --> G[Dashboard outlook and shortfall warnings]
    G -->|Continue tracking| D
    H[Manual website price or Chrome checkout] --> I[Optional Java affordability check]
    F --> I
    I --> J[Score and Java warning]
    J --> K[ILMU explanation when available]
    J --> L[Student decision]
    K --> L
    L -->|Record a completed purchase| D
```

Java will update the spending profile from recorded expenses. Trying a price leaves the ledger unchanged. Screenshot-assisted entry, with student confirmation, is a planned onboarding enhancement.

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
