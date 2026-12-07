<div align="center">

<img src="assets/readme/hero.png" alt="CentsibleSpends — Know before you spend. Learn, Predict, Evaluate." width="100%">

### Your balance tells you what you have. Your habits reveal what you might need.

**CentsibleSpends is an adaptive personal finance system designed to learn how students spend, anticipate financial risks and evaluate purchases before they happen.**

`🧠 LEARN` · `📈 PREDICT` · `🛒 EVALUATE`

WIX1002 · Fundamentals of Programming Hackathon · 2026/2027  
Universiti Malaya · Track 08 — Fintech & Personal Finance

[What makes us different](#what-makes-us-different) · [Adaptive intelligence](#adaptive-spending-intelligence) · [Financial warnings](#predictive-financial-insights) · [Purchase scoring](#predictive-purchase-scoring) · [Features](#core-features) · [Setup](#getting-started)

</div>

---

## Overview

> **Two students. RM800 each. The same RM200 purchase. One could finish the month with RM400; the other could be RM150 short.**

A current balance cannot tell you everything. Students who spend heavily at the beginning of the month have different financial needs from those who spend more towards the end. Even with identical balances, their ability to afford a purchase can be very different.

CentsibleSpends is built around that insight. Rather than stopping at transaction tracking, it is designed to turn financial records into a **personal spending profile**, that profile into a **forecast of future expenses**, and those forecasts into **timely warnings and personalised purchase assessments**.

The website is the student's financial management hub. The Chrome extension brings the same intelligence to the point of purchase — not a separate budgeting tool, but another way to use the student's existing financial profile.

> **Development note:** The website and extension prototypes are connected to the Java server. Adaptive forecasting, proactive warnings, affordability scoring, persistence and ILMU API integration are still under development. The examples below illustrate the intended system.

## What makes us different

### From recording yesterday to preparing for tomorrow

| | Tracking-only workflow | CentsibleSpends' approach |
| :--- | :--- | :--- |
| 🧠 **Personalisation** | Categorise past transactions | Learn *when* and *how* each student spends; update an individual profile as records accumulate. |
| 📈 **Forecasting** | Show expenditure so far | Estimate remaining expenses and the likely month-end balance using personal spending patterns. |
| ⚠️ **Early warnings** | Review a budget after spending | Flag predicted financial pressure on the dashboard **before** funds are depleted, without waiting for checkout. |
| 🛒 **Purchase decisions** | Check today's balance or remaining budget | Test a specific purchase against future expenses, commitments and protected savings. |
| 🔄 **Feedback loop** | Store completed transactions | Use confirmed expenses and forecast errors to inform the next financial assessment. |

*This is a comparison of design approaches, not a benchmark against named finance applications. Other products may also offer forecasting, alerts or purchase guidance. Our distinguishing focus is bringing these capabilities together in one student-centred learning and decision cycle.*

<table>
<tr>
<td width="33%" valign="top">
<h3>01 · 🧠 Learn</h3>
<p><b>Not just a spending log.</b></p>
<p>A profile that adapts to your behaviour — including when in the month you tend to spend most.</p>
</td>
<td width="33%" valign="top">
<h3>02 · 📈 Predict</h3>
<p><b>Not just a balance.</b></p>
<p>An estimate of what you may still need to spend, with warnings before potential shortfalls.</p>
</td>
<td width="33%" valign="top">
<h3>03 · 🛒 Evaluate</h3>
<p><b>Not just a budget check.</b></p>
<p>A purchase-specific affordability assessment, explained by ILMU AI, before you commit.</p>
</td>
</tr>
</table>

<div align="center">

**Every confirmed expense informs the next decision.**

</div>

---

## Adaptive spending intelligence

### 01 / LEARN — A financial profile that evolves with you

A fixed monthly spending limit cannot capture the timing of every student's financial needs. The planned learning engine looks beyond totals to recognise the distribution of spending across the month, recurring patterns and expense categories.

The initial profile begins with onboarding and a spending questionnaire. As the student records more dated expenses, Java can refine its estimates from actual behaviour rather than relying solely on self-reported habits.

### One month. Two spending habits. Two very different outcomes.

![December timeline: Student A starts with RM1,600 and spends RM800; Student B starts with RM1,050 and spends RM250. Both have RM800 on 16 December. Forecast expenses are RM200 and RM750. After an additional RM200 purchase, their projected month-end balances are RM400 and −RM150.](assets/readme/spending-patterns.png)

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

Student A typically spends more early in the month; Student B tends to spend more towards the end. Their identical mid-month balances conceal very different expected remaining expenses. Without the purchase, both are projected to stay above zero. With it, Student B faces a predicted RM150 shortfall.

> **A balance-only check sees two affordable RM200 purchases. A forward-looking check sees two different risks.**

*Fictional example assuming no additional income or separately reserved funds. First-half expenses are already reflected in the current balance. Forecast expenses exclude the proposed purchase and represent illustrative estimates based on previously learned habits.*

### How the learning actually works

| Stage | What changes for the student |
| :--- | :--- |
| **Start with a profile** | The questionnaire supplies an initial estimate, clearly distinguished from observed behaviour. |
| **Learn from records** | Dated expenses reveal actual spending timing and categories as sufficient data becomes available. |
| **Update the forecast** | A proposed weighted-average approach gives more importance to recent, sufficiently complete spending records. |
| **Review and refine** | Compare predicted expenses with actual outcomes; incorporate newly confirmed records into future estimates. |

The illustration follows one calendar month, while the learning process can use data from multiple months. A monthly total alone cannot establish spending timing. Missing records are not treated as proof of zero spending.

**What makes it adaptive:** Java updates the spending profile and predictions as financial evidence changes. This is not a claim that the ILMU language model is retrained or that every forecast will be accurate.

---

## Predictive financial insights

### 02 / PREDICT — A warning before the problem, not an explanation after it

The financial dashboard is designed to forecast the student's outlook even when they are not shopping. Instead of requiring a proposed purchase to trigger analysis, it can use the same spending profile and financial commitments to identify upcoming financial pressure.

<table>
<tr>
<td width="50%" valign="top">
<h3>📊 Your spending pattern</h3>
<p>“Your records suggest that you spend more towards the end of the month.”</p>
<p><b>Why it matters:</b> a high balance today may be misleading if most expenses are still ahead.</p>
</td>
<td width="50%" valign="top">
<h3>⚠️ Your upcoming risk</h3>
<p>“You may have only RM50 remaining at month-end before any additional purchases.”</p>
<p><b>Why it matters:</b> the student can reconsider optional expenses while there is still time to act.</p>
</td>
</tr>
<tr>
<td valign="top">
<h3>🎯 Your savings protection</h3>
<p>“Funds reserved for your savings goals are excluded from your discretionary budget.”</p>
<p><b>Why it matters:</b> money in an account is not necessarily money available to spend.</p>
</td>
<td valign="top">
<h3>📈 Your changing outlook</h3>
<p>“Your latest expense records suggest higher spending over the coming weeks.”</p>
<p><b>Why it matters:</b> forecasts can respond to a changing routine instead of remaining fixed.</p>
</td>
</tr>
</table>

*Illustrative planned dashboard messages, not live application outputs. Forecasts depend on available records and are not guarantees.*

These warnings are a core feature in their own right. A student does not need to visit a shopping website to benefit from CentsibleSpends.

---

## Predictive purchase scoring

### 03 / EVALUATE — Make the financial insight useful at the moment of decision

Having enough money to pay for an item today is not the same as being able to afford it while meeting your upcoming needs.

CentsibleSpends is designed to make that distinction visible through a personalised **0–100 affordability score** and a plain-language explanation. The student can assess a price manually on the website or use the Chrome extension at a supported checkout — before payment.

![Concept checkout card: RM199 headphones, RM250 available budget, RM51 remaining, RM300 protected savings, illustrative score 20 out of 100.](assets/readme/checkout-score.png)

| What the assessment considers | Why it matters |
| :--- | :--- |
| 💰 Current funds | Establishes the student's actual financial position. |
| 🎯 Protected savings | Keeps reserved goal funds out of discretionary spending. |
| 📋 Unpaid financial commitments | Accounts for money already needed for obligations. |
| 📈 Predicted upcoming expenses | Looks ahead using the student's individual spending profile, avoiding double-counting commitments. |
| 🛒 Proposed purchase | Measures how this specific decision affects the projected balance. |

**Java calculates. ILMU explains. The student decides.**

The planned Java engine computes the score and financial warning from the supplied figures. ILMU explains those results and relevant risks rather than inventing the score. If ILMU is unavailable, the Java assessment remains useful on its own.

Checking a price does not create an expense. Only after a purchase is confirmed does it become part of the financial record and inform the next forecast.

*The checkout graphic is a separate fictional concept using a preliminary budget-only score of 20/100. It is not the final predictive formula, a live screenshot or a score for either student in the December example.*

---

## Core features

### One financial system, not a collection of disconnected tools

Each supporting feature has a role in the learning and decision cycle. The current prototype and intended functionality are distinguished below.

| Feature | Current prototype | How it supports the intended experience |
| :--- | :--- | :--- |
| **Financial onboarding** | Four-stage onboarding and questionnaire | Establish the student's initial financial and behavioural profile. |
| **Personal dashboard** | Dashboard interface | Display evolving spending insights, projected balances and proactive warnings. |
| **Income and expense management** | Expense recording interface | Supply the dated records that update available funds and teach the forecast engine. |
| **Savings goals** | Multiple savings goals interface | Protect money set aside for individual goals when assessing discretionary spending. |
| **Adaptive profiles and forecasting** | Questionnaire and illustrative December scenario | Refine personal predictions from recorded financial history. |
| **Affordability assessment** | Checkout detection, candidate amount extraction, overlay and Java amount validation | Turn the same forecast into a purchase-specific decision aid through the website or extension. |
| **ILMU AI explanations** | Initial Playground testing | Translate financial calculations into understandable, personalised guidance. |
| **Reports and local storage** | Under development | Retain records across sessions and summarise financial activity using Java text files. |
| **Console interface** | Under development | Provide Scanner-based access to the same Java financial logic. |

Optional enhancements include screenshot-assisted financial onboarding (with student confirmation), AI-assisted checkout amount detection, manual extension assessment, international currency support and expanded cross-website compatibility.

---

## How it works

### A continuous learning cycle, with purchase evaluation when needed

```mermaid
flowchart TD
    A[Financial onboarding] --> B[Initial spending profile]
    A --> C[Funds, commitments and savings]
    D[Record income or confirmed expense] --> C
    D -->|Dated expense history| B
    B --> E[Learn and forecast remaining expenses]
    C --> F[Project month-end balance]
    E --> F
    F --> G[Dashboard outlook and proactive warnings]
    G -->|Continue tracking| D
    H[Manual price or Chrome checkout] --> I[Optional Java affordability check]
    F --> I
    I --> J[Score and financial warning]
    J --> K[ILMU explanation when available]
    J --> L[Student decision]
    K --> L
    L -->|Confirmed purchase only| D
    style B fill:#244d40,stroke:#82b39d,color:#ffffff
    style E fill:#244d40,stroke:#82b39d,color:#ffffff
    style I fill:#244d40,stroke:#82b39d,color:#ffffff
    style G fill:#594825,stroke:#d4aa65,color:#ffffff
```

The planned Java financial engine is shared by the website, Chrome extension and Scanner-based console. The dashboard and forecasts can operate without a checkout; a purchase assessment is an optional extension of the same intelligence. Financial calculations, business rules, data management and AI communication are designed to remain in Java.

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

**SDG 4 — Quality Education:** develop financial literacy by helping students understand spending habits and the consequences of everyday decisions.  
**SDG 12 — Responsible Consumption and Production:** encourage more deliberate consumption by showing the possible financial impact of purchases before payment.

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

### Implemented prototype foundations

- [x] GitHub setup and Java environment
- [x] Java HTTP server foundation
- [x] Four-stage financial onboarding interface
- [x] Multiple savings goals interface
- [x] Spending behaviour questionnaire
- [x] Financial dashboard interface
- [x] Expense recording interface
- [x] Cross-website checkout detection prototype
- [x] Automatic checkout amount extraction
- [x] Checkout assessment overlay
- [x] Chrome extension-to-Java communication
- [x] Java checkout amount validation
- [x] Initial ILMU Playground testing

### In development

- [ ] Java financial management classes
- [ ] Adaptive spending profiles and expense forecasting
- [ ] Dashboard-based proactive financial warnings
- [ ] Affordability scoring algorithm
- [ ] Affordability score visualisation
- [ ] Manual website purchase assessment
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

**CentsibleSpends.** · Learn your habits. Anticipate your needs. Know before you spend.

</div>
