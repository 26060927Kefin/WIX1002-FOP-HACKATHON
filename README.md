<div align="center">

<br>

<h1>CentsibleSpends.</h1>

<p><strong>Know before you spend.</strong></p>

<p>
An adaptive financial assistant that learns your spending habits,<br>
predicts future expenses and evaluates purchases before checkout.
</p>

<br>

![Java](https://img.shields.io/badge/Java-25-244D40?style=for-the-badge)
![Chrome](https://img.shields.io/badge/Chrome-Extension-244D40?style=for-the-badge&logo=googlechrome&logoColor=white)
![ILMU](https://img.shields.io/badge/ILMU-AI-244D40?style=for-the-badge)

<sub>UNIVERSITI MALAYA &nbsp; / &nbsp; WIX1002 HACKATHON &nbsp; / &nbsp; TRACK 08</sub>

<br><br>

[Overview](#overview) &nbsp; • &nbsp;
[How It Works](#how-it-works) &nbsp; • &nbsp;
[Setup](#getting-started) &nbsp; • &nbsp;
[Contributing](#contributing) &nbsp; • &nbsp;
[Team](#the-team)

<br>

</div>

---

## 01 &nbsp; Overview

### Having enough money doesn't always mean you can afford it.

As university students, we all spend differently. Some of us
spend most of our allowance at the beginning of the month,
while others spend more towards the end.

A current account balance alone doesn't tell the whole story.

**CentsibleSpends** is an adaptive, AI-assisted purchase
affordability tool that takes individual spending behaviour
into account before a purchase is made.

By learning from historical expenses, the application builds
a personalised spending profile, forecasts upcoming expenses
and uses those predictions to evaluate purchases at checkout.

The goal is simple: understand the impact of spending money
before it leaves your account.

<br>

<table>
<tr>
<td width="33%" align="center">
<h3>01 / Learn</h3>
Build an individual spending profile from financial records
and personal spending habits.
</td>
<td width="33%" align="center">
<h3>02 / Predict</h3>
Estimate upcoming expenses and adapt predictions as new
spending records become available.
</td>
<td width="33%" align="center">
<h3>03 / Evaluate</h3>
Generate a personalised affordability score before completing
a purchase.
</td>
</tr>
</table>

<br>

## 02 &nbsp; The Intelligence Behind the Score

### Same balance. Different spending habits.

Consider two students who both spend RM1,000 per month.

| Period | Student A | Student B |
| :--- | ---: | ---: |
| Week 1 | RM600 | RM100 |
| Week 2 | RM200 | RM150 |
| Week 3 | RM150 | RM250 |
| Week 4 | RM50 | RM500 |
| **Monthly total** | **RM1,000** | **RM1,000** |

```text
STUDENT A                         STUDENT B
Front-loaded spender              End-of-month spender

W1  ████████████  600             W1  ██          100
W2  ████          200             W2  ███         150
W3  ███           150             W3  █████       250
W4  █              50             W4  ██████████  500
```

Both students enter Week 3 with RM600 available after
reserving essential expenses and savings.

Both want to purchase the same RM200 item.

| Assessment | Student A | Student B |
| :--- | ---: | ---: |
| Available funds | RM600 | RM600 |
| Purchase amount | −RM200 | −RM200 |
| Predicted upcoming expenses | −RM200 | −RM750 |
| **Projected balance** | **RM200** | **−RM350** |
| Predicted risk | Lower | Higher |

Despite having the same available funds, the purchase has
a different predicted financial impact on each student.

This is why CentsibleSpends considers spending behaviour
rather than relying on balance alone.

<sub>Illustrative scenario using fictional data. Predicted
expenses exclude commitments that have already been reserved.</sub>

<br>

## 03 &nbsp; The Checkout Experience

<div align="center">

<sub>CENTSIBLESPENDS / PURCHASE ASSESSMENT</sub>

<h3>Wireless Headphones</h3>

RM 199.00

<h1>20 <sub>/ 100</sub></h1>

![Score](https://img.shields.io/badge/Affordability-Limited-C28B36?style=for-the-badge)

</div>

<br>

| Financial overview | Amount |
| :--- | ---: |
| Available spending budget | RM250.00 |
| Purchase amount | −RM199.00 |
| Remaining spending budget | RM51.00 |
| Protected savings | RM300.00 |

> **ILMU Insight**
>
> This purchase would consume nearly 80% of your available
> spending budget. Your protected savings remain unaffected,
> but you would have limited flexibility for upcoming expenses.

<div align="center">

<sub>CONCEPT PREVIEW · FICTIONAL FINANCIAL DATA</sub>

</div>

<br>

The affordability score evaluates the relationship between
a proposed purchase, available funds, financial commitments,
protected savings and predicted future expenses.

Java performs the financial calculations, while ILMU AI
explains the results and communicates potential risks.

The student always makes the final purchasing decision.

*The score shown above uses a preliminary budget-based
formula. The complete predictive scoring algorithm is
currently under development.*

<br>

## 04 &nbsp; How It Works

```mermaid
flowchart TD
    A["Financial Onboarding"] --> B["Spending Profile"]
    B --> C["Predict Future Expenses"]
    C --> D["Affordability Calculator"]
    E["Checkout Amount"] --> D
    D --> F["Personalised Score"]
    F --> G["ILMU AI Explanation"]
    G --> H["Checkout Warning"]
    F --> H
    H --> I["Confirmed Spending Records"]
    I --> B

    style B fill:#244D40,stroke:#244D40,color:#ffffff
    style C fill:#244D40,stroke:#244D40,color:#ffffff
    style D fill:#244D40,stroke:#244D40,color:#ffffff
    style F fill:#244D40,stroke:#244D40,color:#ffffff
```

### Continuous adaptation

The initial spending profile is established through
financial onboarding and a spending questionnaire.

As more financial records are collected, the application
updates its profile and compares previous predictions with
actual spending.

Our proposed forecasting approach uses historical comparisons
and weighted averages, placing greater importance on recent
spending behaviour.

The application adapts its calculations rather than retraining
the ILMU language model itself.

<br>

## 05 &nbsp; Features

| Core Features | |
| :--- | :--- |
| **Adaptive Spending Intelligence** | Learns and updates individual spending patterns. |
| **Predictive Expense Forecasting** | Estimates upcoming financial needs. |
| **Affordability Scoring** | Evaluates purchases on a personalised 0–100 scale. |
| **Checkout Assistance** | Delivers assessments and warnings through a Chrome extension. |
| **Explainable AI** | Communicates the reasoning behind financial assessments. |

<details>
<summary><b>Supporting features</b></summary>

<br>

- Personal financial dashboard
- Financial onboarding and spending questionnaire
- Screenshot-assisted financial data extraction
- Income and expense management
- Savings goal protection
- Historical spending records
- Manual purchase evaluation
- Locally generated financial reports
- Java-based fallback when ILMU is unavailable

</details>

<details>
<summary><b>Sustainability and financial literacy</b></summary>

<br>

**SDG 4 — Quality Education**

Encouraging financial literacy by helping students understand
their spending behaviour and financial decisions.

**SDG 12 — Responsible Consumption and Production**

Encouraging more thoughtful consumption by evaluating the
potential impact of purchases before spending.

</details>

<br>

## 06 &nbsp; Built With

<div align="center">

![Java](https://img.shields.io/badge/Java-25-E76F00?style=flat-square)
![HTML](https://img.shields.io/badge/HTML5-E34F26?style=flat-square&logo=html5&logoColor=white)
![CSS](https://img.shields.io/badge/CSS-1572B6?style=flat-square&logo=css&logoColor=white)
![JavaScript](https://img.shields.io/badge/JavaScript-F7DF1E?style=flat-square&logo=javascript&logoColor=black)
![Git](https://img.shields.io/badge/Git-F05032?style=flat-square&logo=git&logoColor=white)

</div>

| Component | Technology |
| :--- | :--- |
| Financial logic & forecasting | Java |
| Local backend | Java HTTP Server |
| Website | HTML, CSS, JavaScript |
| Browser extension | Chrome Manifest V3 |
| Artificial intelligence | ILMU AI API |
| Data storage | Local text files |
| Version control | Git & GitHub |

<br>

## Getting Started

> **Development status**
>
> The website, Java server and Chrome extension connectivity
> foundation is working. Financial features, adaptive
> forecasting and AI integration are still in development.

### Prerequisites

- Java JDK 25
- Visual Studio Code
- Extension Pack for Java
- Git
- Google Chrome

Verify your installations:

```powershell
java -version
javac -version
git --version
```

### Clone the repository

Skip this step if you have already cloned the project.

```powershell
git clone https://github.com/reyfrommars/WIX1002-FOP-HACKATHON.git
cd WIX1002-FOP-HACKATHON
code .
```

Make sure your GitHub account has access to the repository.

### Switch to your assigned branch

```powershell
git fetch --prune origin
git branch -a
```

| Member | Command |
| :--- | :--- |
| Reynard | `git switch rey` |
| Hafsa | `git switch hafsa` |
| Farihin | `git switch farihin` |
| Kefin | `git switch kefin` |

Check your current branch and retrieve the latest updates:

```powershell
git branch --show-current
git status
git pull origin main
```

Run the pull command while on your own development branch
with a clean working tree.

If your local branch still ends with `-dev`, contact
Reynard before renaming or deleting anything.

<details>
<summary>Git asks how to reconcile divergent branches?</summary>

<br>

Run:

```powershell
git config pull.rebase false
git pull origin main
```

This configures Git to use merging rather than rebasing
when pulling updates in this repository.

</details>

<br>

## Running the Application

### Website

Open PowerShell in the root directory of the repository.

```powershell
java src/WebServer.java
```

Visit:

**http://localhost:8080/**

Click **Test Java Connection**.

The expected response is:

```text
CentsibleSpends backend is working!
```

Keep the terminal running while using the application.

| Action | Instruction |
| :--- | :--- |
| Stop server | `Ctrl + C` |
| Restart server | Run the startup command again after stopping |
| Java changes | Restart server |
| HTML changes | Refresh browser |

The startup command may change as additional Java classes
are integrated.

### Chrome Extension

1. Open `chrome://extensions/` in Google Chrome.
2. Enable **Developer mode**.
3. Click **Load unpacked**.
4. Select the project's `extension` folder.
5. Pin CentsibleSpends to your Chrome toolbar.
6. Open the extension and test the Java connection.

The Java server must remain running.

Reload the extension whenever its files are modified.

<br>

<details>
<summary><b>Project directory</b></summary>

<br>

```text
WIX1002-FOP-HACKATHON/
│
├── src/                   Java backend
│   ├── Main.java
│   └── WebServer.java
│
├── website/               Financial dashboard
│   └── index.html
│
├── extension/             Chrome extension
│   ├── manifest.json
│   ├── popup.html
│   └── popup.js
│
├── demo-store/            Checkout testing
├── data/                  Local financial records
├── reports/               Generated reports
│
├── .gitignore
├── config.example.txt
└── README.md
```

The directory structure will expand throughout development.

Git does not track empty directories, so some folders
may not appear immediately after cloning.

</details>

<br>

## Contributing

The `main` branch contains our shared working version.

Each member should develop on their own branch.

### Before working

```powershell
git branch --show-current
git status
git pull origin main
```

### After working

Review and save your changes.

```powershell
git status
git diff
git add .
git diff --cached
git commit -m "Describe what you changed"
```

Check that no credentials or private financial records
have been staged before committing.

Push to your respective branch:

| Member | Command |
| :--- | :--- |
| Reynard | `git push origin rey` |
| Hafsa | `git push origin hafsa` |
| Farihin | `git push origin farihin` |
| Kefin | `git push origin kefin` |

<details>
<summary><b>Team development guidelines</b></summary>

<br>

- Work on your assigned branch, not directly on `main`.
- Retrieve the latest updates before starting work.
- Test your code before pushing.
- Use meaningful commit messages.
- Discuss changes to shared classes and methods.
- Inform the team before merging into `main`.
- Do not force push or overwrite another member's work.
- Discuss merge conflicts before resolving them.

</details>

<br>

## Development Roadmap

| Milestone | Status |
| :--- | :---: |
| Project foundation | ![Done](https://img.shields.io/badge/Complete-244D40?style=flat-square) |
| Java, website & extension connectivity | ![Done](https://img.shields.io/badge/Complete-244D40?style=flat-square) |
| Java class architecture | Pending |
| Financial onboarding & dashboard | Pending |
| Adaptive spending profiles | Pending |
| Predictive expense forecasting | Pending |
| Affordability scoring engine | Pending |
| Checkout detection & warnings | Pending |
| ILMU API integration | Pending |
| File handling & reports | Pending |
| Testing & documentation | Pending |

<br>

<details>
<summary><b>Privacy & API security</b></summary>

<br>

Financial records are intended to remain stored locally
on the student's device wherever possible.

- Store ILMU credentials locally in `config.txt`.
- Never upload API keys to GitHub.
- Use `config.example.txt` as a reference.
- Use fictional financial data during development.
- Never commit personal financial records, screenshots
  or private AI logs.
- Share only necessary information with ILMU, with
  the user's knowledge and consent.

CentsibleSpends does not directly access bank accounts,
banking credentials or execute financial transactions.

</details>

<details>
<summary><b>Limitations</b></summary>

<br>

CentsibleSpends is a student-developed hackathon prototype.

Predictions depend on the accuracy and completeness of
available financial records. Unexpected expenses and changing
spending habits may affect the results.

New users begin with questionnaire-based estimates until
sufficient spending history becomes available.

Monthly spending summaries alone cannot establish when
individual expenses occurred. Dated transactions or consistent
periodic summaries are needed for more detailed forecasting.

The affordability score is not a credit score or a validated
professional financial assessment.

The application supports decisions rather than making them
on behalf of its users.

</details>

<br>

---

## The Team

<div align="center">

<h3>Team Coders</h3>

<sub>FACULTY OF COMPUTER SCIENCE AND INFORMATION TECHNOLOGY</sub>

**Universiti Malaya · 2026/2027**

<br>

| Team Member | Branch |
| :--- | :---: |
| Reynard Marsleiter Supriyanto | `rey` |
| Hafsa Zahid | `hafsa` |
| Muhammad Aimin Farihin Bin A'rif | `farihin` |
| Kefin Ramadhan Yuswandhi | `kefin` |

<br>

WIX1002 — Fundamentals of Programming  
Track 08 — Fintech & Personal Finance

</div>

---

<div align="center">

<br>

<h2>CentsibleSpends.</h2>

<strong>Learn your habits. Predict your expenses.<br>
Evaluate your purchases.</strong>

<br><br>

<sub>KNOW BEFORE YOU SPEND.</sub>

<br><br>

</div>
