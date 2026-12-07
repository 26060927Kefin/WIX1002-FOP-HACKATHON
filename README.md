<div align="center">

<img src="assets/readme/hero.png" alt="CentsibleSpends — Know before you spend. Learn, Predict, Evaluate." width="100%">

### Your money. Your habits. Smarter decisions.

**An adaptive personal finance system that learns from your past to help you prepare for your future.**

`LEARN` · `PREDICT` · `EVALUATE`

WIX1002 · Fundamentals of Programming Hackathon · 2026/2027

[Overview](#overview) · [Adaptive Intelligence](#adaptive-spending-intelligence) · [Financial Insights](#predictive-financial-insights) · [Purchase Scoring](#predictive-purchase-scoring) · [Features](#core-features) · [Setup](#getting-started) · [Team](#team)

</div>

---

## Overview

> **What if your finances could warn you before something goes wrong?**

Knowing where your money went is useful. Knowing where it is likely to go next is even more valuable.

**CentsibleSpends** is an adaptive personal finance management system for students, designed to learn individual spending habits, forecast future expenses and warn of potential financial shortages. It turns those insights into personalised affordability assessments for everyday purchasing decisions.

Instead of treating every student with the same balance as financially identical, CentsibleSpends considers *how they spend, what they still need to pay for, and what they want to save*.

## Our approach

<table>
<tr>
<td width="33%" valign="top">
<h3>🧠 Learn</h3>
<p>Build a personalised spending profile from financial records and spending habits. Refine it as more expenses are recorded.</p>
</td>
<td width="33%" valign="top">
<h3>📈 Predict</h3>
<p>Forecast upcoming expenses and warn of potential financial shortages before they occur — even when you are not shopping.</p>
</td>
<td width="33%" valign="top">
<h3>🛒 Evaluate</h3>
<p>Check whether a proposed purchase is sensible with a personalised affordability score and an explanation from ILMU AI.</p>
</td>
</tr>
</table>

These three pillars form a continuous learning cycle. Every new confirmed expense helps the system build a more informed picture of the student's finances.

---

## Adaptive spending intelligence

### Everyone spends differently. Your financial assistant should understand that.

Some students spend heavily at the beginning of the month, while others spend more towards the end. CentsibleSpends is designed to recognise these differences and use them to anticipate future expenses.

![December timeline: Student A starts with RM1,600 and spends RM800; Student B starts with RM1,050 and spends RM250. Both have RM800 on 16 December. Forecast expenses are RM200 and RM750. After an additional RM200 purchase, their projected month-end balances are RM400 and −RM150.](assets/readme/spending-patterns.png)

### One month. Two spending habits.

| December timeline | Student A | Student B |
| :--- | ---: | ---: |
| Starting money — 1 Dec | RM1,600 | RM1,050 |
| Actual expenses — 1–15 Dec | −RM800 | −RM250 |
| **Current balance — 16 Dec** | **RM800** | **RM800** |
| Forecast expenses — 16–31 Dec | −RM200 | −RM750 |
| Projected balance without purchase | RM600 | RM50 |
| Proposed headphones — 16 Dec | −RM200 | −RM200 |
| **Projected balance after purchase — 31 Dec** | **RM400** | **−RM150** |
| Financial outlook | 🟢 Within estimated budget | 🔴 Risk of overspending |

Student A typically spends more early in the month, while Student B tends to spend more towards the end. Although both have RM800 on 16 December, their remaining expected expenses differ. Student A is expected to have enough money after the purchase; Student B risks a shortfall.

> **Same balance. Same purchase. Different financial realities.**

*Fictional example assuming no additional income or separately reserved funds. First-half expenses are already reflected in the current balance. Forecast expenses exclude the proposed purchase and are illustrative estimates based on previously learned habits.*

### How the system adapts

- Establish an initial spending profile through financial onboarding and a spending behaviour questionnaire.
- Analyse dated expense records to identify individual spending patterns and categories.
- Refine the profile and forecasts as sufficient historical data becomes available.
- Give more weight to recent spending through a proposed weighted-average approach.
- Compare previous forecasts with recorded outcomes.

The example follows one calendar month, but the learning process can use records from multiple months. Java updates the financial estimates; CentsibleSpends does not retrain the ILMU language model.

---

## Predictive financial insights

### Don't just track financial problems. Anticipate them.

CentsibleSpends is designed to identify potential financial risks independently of the checkout process. The dashboard will provide a personalised financial outlook, helping students take action before a shortage occurs.

| Insight | Illustrative message |
| :--- | :--- |
| 🧠 Spending behaviour | Your records suggest that you spend more towards the end of the month. |
| ⚠️ Budget warning | You may have only RM50 left at month-end before any additional purchases. |
| 🎯 Savings protection | Funds reserved for your savings goals are excluded from your discretionary budget. |
| 📈 Expense forecasting | Your spending patterns suggest higher expected expenses in the coming weeks. |
| 💡 Personalised guidance | See how reducing optional spending could improve your financial outlook. |

These are examples of the planned dashboard insights, not live application outputs.

---

## Predictive purchase scoring

### You can buy it. But can you afford it?

CentsibleSpends extends the same financial intelligence to everyday purchasing decisions. A student can assess a proposed purchase by entering its price on the website or using the Chrome extension at a supported online checkout.

![Concept checkout card: RM199 headphones, RM250 available budget, RM51 remaining, RM300 protected savings, illustrative score 20 out of 100.](assets/readme/checkout-score.png)

The planned Java affordability calculator considers:

- Current funds and protected savings
- Outstanding financial commitments
- Predicted upcoming expenses
- Proposed purchase amount
- Projected financial position after the purchase

Java will calculate a personalised **0–100 affordability score**, while ILMU AI will explain the results and potential risks in everyday language. The Java score and warning remain available if ILMU is unavailable.

The assessment happens **before committing to a purchase**. After a purchase is completed, only confirmed expenses are recorded and used to update the spending profile. The student remains in control of every purchasing decision.

*The checkout illustration uses fictional data and a preliminary budget-only score of 20/100. It is not a live application screenshot or the final predictive scoring formula.*

---

## Core features

Our financial intelligence is supported by a complete set of personal finance tools. The following table distinguishes the current prototype from the intended capabilities.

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

Optional planned enhancements include screenshot-assisted financial onboarding (with student confirmation), AI-assisted checkout amount detection and expanded cross-website compatibility.

---

## How it works

The planned workflow combines continuous financial management with optional purchase evaluation. A new financial record updates the forecast whether or not the student checks a price.

```mermaid
flowchart TD
    A[Financial onboarding] --> B[Initial spending profile]
    A --> C[Balance, commitments and savings goals]
    D[Record income or confirm an expense] --> C
    D -->|Recorded expenses| B
    B --> E[Forecast upcoming expenses]
    C --> F[Project month-end balance]
    E --> F
    F --> G[Dashboard outlook and shortfall warnings]
    G -->|Continue tracking| D
    H[Manual website price or Chrome checkout] --> I[Java affordability check]
    F --> I
    I --> J[Score and Java warning]
    J --> K[ILMU explanation when available]
    J --> L[Student decision]
    K --> L
    L -->|Record a completed purchase| D
    style B fill:#244d40,stroke:#82b39d,color:#ffffff
    style E fill:#244d40,stroke:#82b39d,color:#ffffff
    style I fill:#244d40,stroke:#82b39d,color:#ffffff
    style G fill:#594825,stroke:#d4aa65,color:#ffffff
```

Financial management and predictive analysis operate independently of checkout. Purchase evaluation is an extension of the same underlying financial intelligence. Trying a price leaves the ledger unchanged.

All core financial calculations, business rules, data management and AI communication are designed to run in Java. The website, Chrome extension and Scanner-based console are intended to share that financial engine.

---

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
