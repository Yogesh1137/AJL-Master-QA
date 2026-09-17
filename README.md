# AJL Master QA Automation

Selenium-based UI automation project for validating selected AJL Master application workflows.

## Project Overview

This repository contains a Java Selenium automation framework developed for AJL Master QA. The current implementation follows the Page Object Model (POM) approach and uses TestNG for test execution.

### Technology Stack

| Component | Technology |
|---|---|
| Language | Java |
| UI Automation | Selenium WebDriver 4.18.1 |
| Test Framework | TestNG 7.9.0 |
| Build Tool | Maven |
| Design Pattern | Page Object Model (POM) |
| Reporting | Extent Reports 5.1.1 |
| Test Data Utility | Apache POI 5.2.3 |
| Browser | Google Chrome |

## Current Automated Master Flows

### 1. Login Flow

The Login automation currently covers:

- Enter configured username
- Enter configured password
- Submit Login
- Verify the displayed logged-in username against the configured username using a TestNG assertion
- Logout from the application

**Flow:**

`Valid Login -> Verify Logged-in Username -> Logout`

### 2. Crew Transfer Flow

The Crew Transfer automation currently covers:

- Login to the application
- Open the sidebar menu
- Navigate to Staff & User Management
- Open Crew Transfer
- Open Add Employee Transfer form
- Search and select employee
- Search and select organization unit
- Save organization selection
- Select department
- Enter transfer reason
- Submit the Employee Transfer form

**Flow:**

`Login -> Staff & User Management -> Crew Transfer -> Add Employee Transfer -> Select Employee -> Select Organization Unit -> Select Department -> Enter Reason -> Submit`

> **Current validation status:** The Crew Transfer workflow performs the form submission actions, but a final assertion for successful transfer creation (for example, success message or created-record verification) has not yet been implemented.

## Automated Scenario Coverage

| No. | Master Flow | Automated Scenario | Status |
|---:|---|---|---|
| 1 | Login | Verify valid user login | Automated |
| 2 | Login | Verify logged-in username | Automated with assertion |
| 3 | Logout | Perform user logout | Automated |
| 4 | Staff & User Management | Navigate to Crew Transfer | Automated |
| 5 | Crew Transfer | Open Add Employee Transfer form | Automated |
| 6 | Crew Transfer | Search and select employee | Automated |
| 7 | Crew Transfer | Search and select organization unit | Automated |
| 8 | Crew Transfer | Save selected organization unit | Automated |
| 9 | Crew Transfer | Select department | Automated |
| 10 | Crew Transfer | Enter transfer reason | Automated |
| 11 | Crew Transfer | Submit employee transfer | Automated |
| 12 | End-to-End Crew Transfer | Execute Login through Employee Transfer submission | Automated; final success validation pending |

## Project Structure

```text
AJL-Master-QA/
└── AJLMaster_Automation/
    ├── pom.xml
    └── src/
        ├── main/
        │   ├── java/ajlmaster/qa/
        │   │   ├── base/
        │   │   │   └── BaseSetup.java
        │   │   ├── pages/
        │   │   │   ├── LoginPage.java
        │   │   │   └── CrewTransferPage.java
        │   │   └── utils/
        │   │       ├── ConfigReader.java
        │   │       ├── ExcelUtil.java
        │   │       ├── ExtentReportManager.java
        │   │       ├── ScreenshotUtil.java
        │   │       └── TestListener.java
        │   └── resources/
        │       └── config.properties
        └── test/java/ajlmaster/qa/tests/
            ├── LoginPageTest.java
            ├── CrewTransferPageTest.java
            └── AjlMasterTests.xml
```

## Framework Design

### Base Setup

`BaseSetup.java` handles common browser lifecycle activities for each TestNG test:

1. Launch Chrome
2. Maximize browser window
3. Navigate to the configured application URL
4. Execute the test
5. Quit the browser after execution

### Page Object Model

Application locators and UI actions are separated from the TestNG test classes:

- `LoginPage.java` - Login, username verification and logout actions
- `CrewTransferPage.java` - Crew Transfer navigation and form actions

This keeps test classes concise and makes UI changes easier to maintain.

### Configuration

`ConfigReader.java` reads environment/test values from:

```text
src/main/resources/config.properties
```

Credentials and environment-specific values should not be committed as plain text to a public repository. Use local configuration or an appropriate secret-management approach for sensitive values.

### Reporting and Failure Evidence

The framework includes an Extent Reports listener. Test results are written to:

```text
test-output/ExtentReport.html
```

On test failure, the listener captures a browser screenshot and attaches it to the report.

## Test Suite

`AjlMasterTests.xml` currently executes:

- `LoginPageTest`
- `CrewTransferPageTest`

## How to Run

### Prerequisites

- Java/JDK installed
- Maven installed
- Google Chrome installed
- Required `config.properties` values configured locally

### Run with Maven

From the `AJLMaster_Automation` directory, run:

```bash
mvn clean test
```

The TestNG suite can also be run from an IDE such as Eclipse or IntelliJ IDEA.

## Current Validation Status

**Login:** Functional flow is automated and the logged-in username is validated using a TestNG assertion.

**Crew Transfer:** The end-to-end UI actions up to form submission are automated. A final business validation should be added to confirm that the employee transfer was actually created successfully.

## Recommended Next Improvements

- Add success-message or created-record assertion for Crew Transfer
- Replace fixed `Thread.sleep()` with explicit waits
- Parameterize department and reason values instead of hard-coding them
- Add negative Login scenarios
- Add Crew Transfer mandatory-field and invalid-data scenarios
- Expand data-driven execution using the existing Excel utility
- Continue adding Master modules using the same Page Object Model structure

## Repository Review Guide

For a quick review of the automation implementation, start with:

```text
AJLMaster_Automation/src/test/java/ajlmaster/qa/tests/
```

Then review the corresponding Page Object classes under:

```text
AJLMaster_Automation/src/main/java/ajlmaster/qa/pages/
```

The test classes show the business flows being executed, while the Page Object classes contain the detailed Selenium locators and UI actions.

---

**Project:** AJL Master QA Automation  
**Purpose:** UI functional automation and regression support  
**Current automated areas:** Login and Crew Transfer
