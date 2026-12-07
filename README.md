<div align="center">

# CentsibleSpends

### Know before you spend.

**Learn · Predict · Evaluate**

*Understanding your spending habits today to make better
financial decisions tomorrow.*

<br>

**WIX1002 — Fundamentals of Programming Hackathon**  
Team Coders · Track 8: Fintech & Personal Finance

![Java](https://img.shields.io/badge/Java-25-E76F00?style=flat-square)
![JavaScript](https://img.shields.io/badge/JavaScript-F7DF1E?style=flat-square&logo=javascript&logoColor=black)
![Chrome](https://img.shields.io/badge/Chrome-Extension-4285F4?style=flat-square&logo=googlechrome&logoColor=white)
![ILMU](https://img.shields.io/badge/Powered_by-ILMU_AI-256B54?style=flat-square)
![Status](https://img.shields.io/badge/Status-In_Development-E5A93D?style=flat-square)

[About](#about) · [Our Approach](#our-approach) · [How It Works](#how-it-works) · [Features](#features) · [Team](#team) · [Getting Started](#getting-started)

</div>

---

## About

**Just because you have enough money to buy something,
does it mean you can actually afford it?**

As university students, we all have different spending habits.
Some of us spend most of our allowance during the first week
of the month, while others gradually spend more towards the end.

A person's current balance does not necessarily reflect
their future financial needs.

Most budgeting applications focus on expenses that have already
occurred. With CentsibleSpends, we wanted to approach the
problem from a different perspective.

CentsibleSpends is an adaptive, AI-assisted purchase affordability
tool that learns from individual spending habits, predicts
potential future expenses and helps students evaluate purchases
before completing their checkout.

By combining financial records, behavioural analysis,
Java-based predictive calculations and ILMU AI, the application
aims to provide a personalised affordability score that becomes
more informed as additional spending data becomes available.

Rather than simply understanding where our money has gone,
we want to understand where it might go next.

---

## Our Approach

<div align="center">

### Learn. Predict. Evaluate.

</div>

| Learn | Predict | Evaluate |
| :--- | :--- | :--- |
| Understand how an individual spends throughout the month. | Estimate upcoming expenses using historical spending patterns. | Assess the financial impact of a purchase before checkout. |
| Personal behavioural profile | Adaptive expense forecasting | Personalised affordability score |

These three components form the foundation of CentsibleSpends.

The more representative the available spending history becomes,
the more personalised the application can make its assessments.

---

## Adaptive Spending Intelligence

Not everyone spends money in the same way.

Even two students with the same monthly allowance and total
monthly expenditure can have very different spending patterns.

CentsibleSpends aims to recognise these differences by gradually
building an individual spending behaviour profile.

### Understanding Spending Patterns

The application is designed to identify characteristics such as:

- Spending heavily at the beginning or end of the month
- Periods of higher and lower expenditure
- Frequently purchased expense categories
- Shopping frequency
- Recurring financial commitments
- Changes in spending behaviour over time

### An Example

Consider two students who both spend RM1,000 every month.

| Spending Period | Student A | Student B |
| :--- | ---: | ---: |
| Week 1 | RM600 | RM100 |
| Week 2 | RM200 | RM150 |
| Week 3 | RM150 | RM250 |
| Week 4 | RM50 | RM500 |
| **Total** | **RM1,000** | **RM1,000** |

```mermaid
xychart-beta
    title "Student A — Front-loaded spending"
    x-axis ["Week 1", "Week 2", "Week 3", "Week 4"]
    y-axis "Expenses (RM)" 0 --> 700
    bar [600, 200, 150, 50]
```

```mermaid
xychart-beta
    title "Student B — End-of-month spending"
    x-axis ["Week 1", "Week 2", "Week 3", "Week 4"]
    y-axis "Expenses (RM)" 0 --> 700
    bar [100, 150, 250, 500]
```

Although their monthly expenditure is identical, their financial
needs at different points in the month are not.

Student A tends to spend heavily at the beginning of the month,
while Student B spends more towards the end.

Recognising these patterns allows CentsibleSpends to provide
different affordability assessments for different individuals,
even when their current balances are identical.

### Continuous Adaptation

The initial behavioural profile is established through a
spending questionnaire and available financial records.

As students continue recording expenses, the application
updates their behavioural profiles and future expense estimates.

Our proposed forecasting approach uses historical comparisons
and weighted averages, giving more importance to recent
spending behaviour.

```mermaid
flowchart TD
    A[Initial Financial Profile] --> B[Spending Behaviour Profile]
    B --> C[Predict Future Expenses]
    C --> D[Evaluate Purchase]
    D --> E[Record Actual Spending]
    E --> F[Compare Predictions with Actual Expenses]
    F --> B

    style B fill:#256b54,color:#fff,stroke:#256b54
    style C fill:#256b54,color:#fff,stroke:#256b54
    style D fill:#256b54,color:#fff,stroke:#256b54
```

The application adapts its calculations as new information
becomes available.

This does not involve retraining the ILMU language model itself.
Instead, Java maintains and updates the individual spending
profile, while ILMU assists with interpreting and explaining
the results.

---

## Predictive Affordability Scoring

The affordability score is where spending behaviour analysis
becomes useful during an actual purchasing decision.

When a student reaches a supported online checkout,
CentsibleSpends aims to evaluate the proposed purchase
on a scale of **0–100**.

The assessment considers:

- Current available funds
- Protected savings
- Upcoming essential expenses
- Historical spending behaviour
- Predicted future expenses
- Purchase amount
- Projected remaining balance

Rather than relying solely on the current account balance,
the score considers what the student's finances could
look like after the purchase and upcoming expenses.

### Same Purchase, Different Financial Impact

Using the two students from the earlier example, suppose
both are entering Week 3 with RM600 available after
reserving essential expenses and savings.

Both students want to purchase the same RM200 item.

Assuming their historical spending patterns continue,
and predicted expenses do not duplicate already reserved funds:

| Financial Assessment | Student A | Student B |
| :--- | ---: | ---: |
| Available funds | RM600 | RM600 |
| Proposed purchase | RM200 | RM200 |
| Predicted remaining expenses | RM200 | RM750 |
| Projected balance without purchase | RM400 | -RM150 |
| **Projected balance after purchase** | **RM200** | **-RM350** |
| Predicted financial risk | Lower | Higher |

Student A may have sufficient flexibility to accommodate
the purchase.

Student B is already expected to experience a budget
shortfall, and the proposed purchase could worsen it.

<div align="center">

**Same balance. Same item. Same price. Different affordability.**

</div>

This is the reasoning behind our personalised scoring system.

### An Example at Checkout

| Purchase Details | |
| :--- | :--- |
| Item | Wireless Headphones |
| Price | RM199.00 |
| Available spending budget | RM250.00 |
| Protected savings | RM300.00 |
| Remaining spending budget | RM51.00 |

<div align="center">

### Illustrative Affordability Score

# 20 / 100

![Affordability](https://img.shields.io/badge/Affordability-Limited-E5A93D?style=for-the-badge)

</div>

> **ILMU Insight — Example**
>
> This purchase would consume nearly 80% of your available
> spending budget. Your protected savings remain unaffected,
> but you would have limited flexibility for upcoming expenses.

The example uses a preliminary budget-based scoring method.
The final scoring formula will also incorporate predictive
expense calculations and behavioural information.

All examples use fictional financial data.

---

## How It Works

### 01 — Financial Onboarding

Students establish their initial financial profile by providing:

- Monthly allowance and other income
- Available funds
- Essential expenses
- Financial commitments
- Savings goals
- Personal spending habits

Optional screenshot-assisted onboarding is intended to reduce
manual data entry by extracting spending information from
supported financial screenshots.

### 02 — Build a Behavioural Profile

Java analyses available financial information and questionnaire
responses to establish an initial spending behaviour profile.

The profile is updated as students provide additional
spending records.

### 03 — Predict Upcoming Expenses

Historical spending patterns are used to estimate future
expenses within the remaining financial period.

Predictions are refined as additional, sufficiently complete
financial records become available.

### 04 — Shop as Usual

Students browse supported online shopping websites.

When a student reaches checkout, the Chrome extension
identifies the proposed purchase amount.

A simulated shopping environment and manual purchase entry
provide alternative testing and evaluation methods.

### 05 — Evaluate Affordability

The Java backend calculates an affordability score based
on the proposed purchase, financial profile and predicted
future spending.

### 06 — Receive Personalised Insights

ILMU AI explains the calculated score and highlights
potential financial risks in understandable language.

Students can use this information to decide whether
to proceed with their purchase.

### 07 — Learn and Adapt

Confirmed purchases and other recorded expenses contribute
towards future spending analysis.

The final purchasing decision always belongs to the student.

---

## Features

### Core Features

| Feature | Description |
| :--- | :--- |
| Adaptive Spending Intelligence | Builds and updates an individual spending behaviour profile. |
| Predictive Expense Forecasting | Estimates upcoming expenses using historical spending patterns. |
| Affordability Scoring | Evaluates proposed purchases using current finances and predicted expenses. |
| Checkout Assistance | Displays personalised affordability scores through a Chrome extension. |
| Explainable AI Insights | Uses ILMU AI to communicate financial reasoning and potential risks. |

### Supporting Features

| Feature | Description |
| :--- | :--- |
| Financial Dashboard | Displays an overview of the student's financial situation. |
| Financial Onboarding | Establishes the initial financial and behavioural profile. |
| Spending Questionnaire | Provides initial estimates when historical data is limited. |
| Screenshot Recognition | Assists with extracting financial information from supported screenshots. |
| Income and Expense Management | Records and organises financial information. |
| Savings Goal Protection | Accounts for money reserved towards financial goals. |
| Historical Spending Records | Provides data for continuous behavioural analysis. |
| Financial Reports | Generates locally stored financial summaries. |
| Manual Purchase Evaluation | Allows students to evaluate purchases outside supported checkout pages. |

---

## Application Architecture

```mermaid
flowchart TD
    A[Financial Onboarding] --> B[Financial Profile]
    C[Historical Spending Records] --> D[Behaviour Analysis]
    B --> D
    D --> E[Expense Prediction]
    B --> F[Affordability Calculator]
    E --> F
    G[Chrome Extension] --> F
    F --> H[Affordability Score]
    H --> I[AIHelper]
    I <--> J[ILMU AI API]
    I --> K[Personalised Explanation]
    H --> L[Checkout Interface]
    K --> L
    L --> M[Student Decision]
    M --> N[Confirmed Purchases]
    N --> C

    style D fill:#256b54,color:#fff,stroke:#256b54
    style E fill:#256b54,color:#fff,stroke:#256b54
    style F fill:#256b54,color:#fff,stroke:#256b54
    style H fill:#256b54,color:#fff,stroke:#256b54
```

### Java and ILMU AI

Java and ILMU serve different purposes within the application.

| Java | ILMU AI |
| :--- | :--- |
| Financial calculations | Personalised explanations |
| Spending behaviour analysis | Interpretation of financial assessments |
| Adaptive expense forecasting | Communication of potential risks |
| Affordability scoring | Screenshot-assisted onboarding |
| File handling and data storage | Natural language financial insights |

Java is responsible for calculating financial results.

ILMU AI explains those results rather than independently
inventing financial values or affordability scores.

If the AI service becomes unavailable, the core financial
calculations should remain functional.

---

## Technology Stack

| Technology | Purpose |
| :--- | :--- |
| Java 25 | Application logic, financial calculations and adaptive forecasting |
| Java HTTP Server | Communication between the website, extension and backend |
| HTML & CSS | Website and extension interfaces |
| JavaScript | Frontend interactions and checkout detection |
| Chrome Manifest V3 | Browser extension development |
| ILMU AI | Financial explanations and assisted data extraction |
| Text Files | Local financial records, reports and AI logs |
| Git & GitHub | Version control and collaboration |

---

## Sustainability

CentsibleSpends aims to contribute towards the following
United Nations Sustainable Development Goals.

| Sustainable Development Goal | Contribution |
| :--- | :--- |
| SDG 4 — Quality Education | Encouraging financial literacy and helping students understand spending behaviour and financial planning. |
| SDG 12 — Responsible Consumption and Production | Encouraging more thoughtful consumption by evaluating purchases before spending. |

---

## Team

<div align="center">

### Team Coders

Universiti Malaya  
Academic Session 2026/2027

</div>

| Team Member | Development Branch |
| :--- | :--- |
| Reynard Marsleiter Supriyanto | `rey` |
| Hafsa Zahid | `hafsa` |
| Muhammad Aimin Farihin Bin A'rif | `farihin` |
| Kefin Ramadhan Yuswandhi | `kefin` |

The `main` branch contains our shared working version.

Each member should develop on their respective branch
to avoid interfering with other members' work.

---

## Getting Started

### 1. Requirements

Make sure you have the following installed:

- Java JDK 25
- Visual Studio Code
- Extension Pack for Java (VS Code)
- Git
- Google Chrome

Verify your installations in PowerShell:

```powershell
java -version
javac -version
git --version
```

### 2. Clone the Repository

Skip this step if you have already cloned the repository.

```powershell
git clone https://github.com/reyfrommars/WIX1002-FOP-HACKATHON.git
cd WIX1002-FOP-HACKATHON
code .
```

Make sure you are signed in to a GitHub account that
has access to the private repository.

### 3. Switch to Your Branch

Open the PowerShell terminal in VS Code.

```powershell
git fetch --prune origin
git branch -a
```

Switch to your respective development branch.

| Member | Command |
| :--- | :--- |
| Reynard | `git switch rey` |
| Hafsa | `git switch hafsa` |
| Farihin | `git switch farihin` |
| Kefin | `git switch kefin` |

Confirm your current branch:

```powershell
git branch --show-current
```

If your local branch still ends with `-dev`, contact
Reynard before renaming or deleting anything.

### 4. Retrieve the Latest Updates

Make sure your existing changes have been saved and committed.

While on your own development branch, run:

```powershell
git status
git pull origin main
```

This brings the latest shared updates into your own branch
without switching you to `main`.

If Git asks how to reconcile divergent branches, run:

```powershell
git config pull.rebase false
git pull origin main
```

This sets merging as the default pull strategy for
this repository.

---

## Running the Project

### Website

Open PowerShell in the root directory of the repository.

Start the Java backend:

```powershell
java src/WebServer.java
```

Open Google Chrome and navigate to:

**http://localhost:8080/**

Click **Test Java Connection**.

The expected response is:

```
CentsibleSpends backend is working!
```

Keep the terminal running while using the application.

To stop the server, press `Ctrl + C`.

Restart the server whenever Java code is modified.

For changes to the current HTML page, simply refresh Chrome.

The startup command may change once additional Java classes
and application components are integrated.

### Chrome Extension

The extension is currently installed locally for
development and testing.

1. Open Google Chrome.
2. Navigate to `chrome://extensions/`.
3. Enable **Developer mode**.
4. Click **Load unpacked**.
5. Select the `extension` folder inside the repository.
6. Pin CentsibleSpends to your Chrome toolbar.
7. Open the extension and click **Test Java Connection**.

The Java backend must be running for the extension
to communicate with the application.

Whenever extension files are modified, reload the extension
through the Chrome extensions page.

### Hosting

The application currently runs locally on each user's computer.

A public hosting service is not required to run the
development version of CentsibleSpends.

---

## Project Structure

```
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
| `src/` | Java classes, financial calculations and adaptive forecasting |
| `website/` | Financial onboarding and dashboard |
| `extension/` | Chrome extension and checkout assistance |
| `demo-store/` | Simulated online shopping environment |
| `data/` | Locally stored financial records |
| `reports/` | Generated financial reports |

The project structure will expand as development progresses.

Empty directories may not appear on GitHub until
they contain files.

---

## Contributing

### Before Starting Work

Confirm that you are on your assigned branch and
retrieve the latest shared updates.

```powershell
git branch --show-current
git status
git pull origin main
```

### After Completing Your Work

Review your changes:

```powershell
git status
git diff
```

Stage and commit your work:

```powershell
git add .
git diff --cached
git commit -m "Describe what you changed"
```

Check that no credentials or private financial data
have been staged before committing.

Push to your respective branch.

| Member | Command |
| :--- | :--- |
| Reynard | `git push origin rey` |
| Hafsa | `git push origin hafsa` |
| Farihin | `git push origin farihin` |
| Kefin | `git push origin kefin` |

### Development Guidelines

- Work on your own branch, not directly on `main`.
- Retrieve the latest updates before starting development.
- Test your code before pushing.
- Use meaningful commit messages.
- Discuss changes to shared Java classes and methods.
- Do not overwrite another member's work.
- Do not force push.
- Inform the team before merging into `main`.
- Discuss merge conflicts before attempting to resolve them.

---

## Privacy & Security

Financial information is personal.

Our approach is to keep financial records stored locally
wherever possible and minimise the information sent to
external AI services.

- Never upload real financial records to GitHub.
- Use fictional financial data during development and testing.
- Store ILMU API credentials locally in `config.txt`.
- Never commit or share API keys through GitHub.
- Use `config.example.txt` as a configuration reference.
- Only share necessary financial information with ILMU AI
  with the user's knowledge and consent.
- Do not upload private transaction screenshots or AI logs
  to the repository.

The application does not directly connect to bank accounts,
access banking credentials or carry out financial transactions.

---

## Limitations

CentsibleSpends is a student-developed hackathon prototype.

Its predictive capabilities depend on the completeness
and accuracy of the financial information provided.

| Limitation | Proposed Approach |
| :--- | :--- |
| Limited historical data | Establish an initial profile through a spending questionnaire. |
| Changing spending behaviour | Give greater importance to recent spending records. |
| Unexpected expenses | Present predictions as estimates rather than guarantees. |
| Incomplete financial screenshots | Request confirmation and additional information when necessary. |
| Limited checkout compatibility | Provide a simulated checkout environment and manual entry. |
| AI service availability | Maintain Java-based financial calculations independently of ILMU. |

Monthly spending summaries alone may not contain enough
information to identify spending patterns within a month.

Dated expenses or consistent periodic spending summaries
are therefore necessary for more detailed behavioural analysis.

The affordability score is not a credit score and has not
been validated as a professional financial assessment tool.

CentsibleSpends provides information to support purchasing
decisions, not make those decisions on behalf of the student.

---

## Development Progress

### Foundation

- [x] Project concept and planning
- [x] GitHub repository and development branches
- [x] Java development environment
- [x] Initial ILMU Playground testing
- [x] Java web server
- [x] Website and backend connection
- [x] Chrome extension and backend connection

### Adaptive Spending Intelligence

- [ ] Initial spending behaviour questionnaire
- [ ] Historical spending records
- [ ] Spending pattern identification
- [ ] Behavioural profile generation
- [ ] Weighted expense forecasting
- [ ] Continuous behavioural profile updates
- [ ] Prediction and actual expense comparison

### Predictive Affordability Scoring

- [ ] Affordability scoring formula
- [ ] Predicted expense integration
- [ ] Protected savings calculations
- [ ] Checkout amount detection
- [ ] Affordability score visualisation
- [ ] Personalised purchase warnings
- [ ] Manual purchase evaluation

### Financial Management

- [ ] Java class architecture
- [ ] Financial onboarding
- [ ] Income and expense management
- [ ] Savings goals
- [ ] Screenshot-assisted onboarding
- [ ] Financial dashboard
- [ ] File handling
- [ ] Financial report generation

### AI Integration

- [ ] ILMU API integration
- [ ] AIHelper implementation
- [ ] Personalised explanation generation
- [ ] AI exception handling
- [ ] Offline calculation fallback
- [ ] AI response logging

### Final Integration

- [ ] Simulated online checkout environment
- [ ] Component integration
- [ ] End-to-end testing
- [ ] Scoring and forecasting scenario testing
- [ ] Project documentation
- [ ] Demonstration video
- [ ] Final submission

---

<div align="center">

# CentsibleSpends

**Learn your habits. Predict your expenses. Evaluate your purchases.**

Developed by Team Coders  
Universiti Malaya · WIX1002 · 2026/2027

*Know before you spend.*

</div>
