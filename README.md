# Selenium Cucumber Test Automation Framework

## Overview

This project demonstrates the design and implementation of a scalable, maintainable, and reusable Test Automation Framework using Selenium WebDriver, Java, Cucumber BDD, TestNG, Maven, JSON Test Data Management, and Log4j2 Logging.

The framework follows industry standard automation design principles such as:

- Page Object Model (POM)
- Business Layer Pattern
- Driver Factory Pattern
- Thread Local Driver Management
- Externalized Configuration Management
- JSON Driven Test Data
- Reusable Utility Components

--------------------------------

## Technology Stack

| Technology | Purpose |
|------------|----------|
| Java 17 | Programming Language |
| Selenium WebDriver | UI Automation |
| Cucumber | BDD Framework |
| TestNG | Test Execution |
| Maven | Build Management |
| Log4j2 | Logging |
| Jackson Databind | JSON Parsing |
| WebDriverManager | Browser Driver Management |

---

## Framework Architecture
CI/CD

↓

pom.xml/testng.xml

↓

Cucumber Runner

↓

Feature Files

↓

Step Definitions

↓

Business Layer

↓

Page Objects

↓

Base Page

↓

Driver Manager

↓

WebDriver

### Shared Components

- ConfigManager
- DriverFactory
- DriverManager
- LoggerManager
- CSVUtils
- GetJsonTestData
- Cucumber Hooks

------------------------------------------------------------

## Project Structure

```text
Assignment
│
├── src/main/java
│   │
│   ├── businesslayer
│   │   ├── CPJacketsBL.java
│   │   ├── CPVideoFeedsBL.java
│   │   ├── DP1SlidesBL.java
│   │   └── DP2FooterLinksBL.java
│   │
│   ├── config
│   │   └── ConfigManager.java
│   │
│   ├── driver
│   │   ├── DriverFactory.java
│   │   └── DriverManager.java
│   │
│   ├── pages
│   │   ├── BasePage.java
│   │   ├── CPHomePage.java
│   │   ├── CPVideoFeedsPage.java
│   │   ├── DP1HomePage.java
│   │   └── DP2HomePage.java
│   │
│   └── utilities
│       ├── CSVUtils.java
│       ├── GetJsonTestData.java
│       └── LoggerManager.java
│
├── src/test/java
│   │
│   ├── hooks
│   │   └── CucumberHooks.java
│   │
│   ├── runners
│   │   └── TestRunner.java
│   │
│   └── stepDefinitions
│       ├── CPJackets.java
│       ├── CPVideoFeeds.java
│       ├── DP1Slides.java
│       └── DP2FooterLinks.java
│
├── src/test/resources
│   │
│   ├── features
│   │   ├── CP_Jackets.feature
│   │   ├── CP_VideoFeeds.feature
│   │   ├── DP1_Slides.feature
│   │   └── DP2_FooterLinks.feature
│   │
│   ├── testdata
│   │   └── slides.json
│   │
│   ├── config.properties
│   └── log4j2.xml
│
└── pom.xml
```

---

## Design Patterns Implemented

### Page Object Model (POM)

All page locators and page actions are maintained within dedicated page classes.

Benefits:

- Improved maintainability
- Reduced code duplication
- Better readability

---

### Business Layer Pattern

Business operations are separated from page interactions.

Flow:

```text
Feature File
      ↓
Step Definition
      ↓
Business Layer
      ↓
Page Object
```

Benefits:

- Better code organization
- Improved reusability
- Easier maintenance

---

## Configuration Management

Application configurations are maintained in:

```text
src/test/resources/config.properties
```

Example:

```properties
browser=chrome
explicitWait=30
cp.url=<application_url>
dp1.url=<application_url>
dp2.url=<application_url>
```

Benefits:

- No hardcoded values
- Easy maintenance
- Environment independence

---

## Test Data Management

JSON files are used to maintain expected test data.

Example:

```json
{
  "slideTitles": [
    "2026 Summer League Notes & Quotes",
    "Join Our Open House Event - RSVP Today"
  ],
  "slideDurations": [
    10,
    10
  ]
}
```

Benefits:

- Easy maintenance
- Externalized test data
- Reusability

---

## Logging

Log4j2 is integrated into the framework.

Example Logs:

```text
INFO - Browser Launched
INFO - Scenario Started
INFO - Total Slides Found : 5
INFO - Footer Links Exported Successfully
INFO - Scenario Completed
```

Log Location:

```text
target/logs/automation.log
```

---

## Driver Management

Driver management is implemented using:

```java
ThreadLocal<WebDriver>
```

Benefits:

- Thread-safe execution
- Parallel execution support
- Better resource management

---

## Automated Test Scenarios

### Test Case 1 – CP Jackets [ Note: This testcase is not working as the Application is Stopping the automated bots ]

Validations:

- Launch CP Application
- Navigate to Men's Jackets
- Capture Jacket Titles
- Capture Jacket Prices
- Handle Pagination
- Export Results

---

### Test Case 2 – CP Video Feeds

Validations:

- Navigate to New & Features
- Capture Total Video Feed Count
- Identify Feeds Older Than or Equal To Three Days
- Generate Feed Statistics

---

### Test Case 3 – DP1 Slides

Validations:

- Capture Total Slide Count
- Capture Slide Titles
- Validate Slide Titles Against JSON Test Data
- Capture Slide Durations
- Validate Durations Against Expected Values

---

### Test Case 4 – DP2 Footer Links

Validations:

- Scroll To Footer
- Capture Footer Hyperlinks
- Export Hyperlinks To CSV
- Identify Duplicate Hyperlinks

---

## Reports Generated

Framework generates:

- Cucumber HTML Report
- Cucumber JSON Report
- JUnit XML Report
- Log File
- CSV Output File

Generated under:

```text
target/
```

---

## Parallel Execution

The framework supports parallel execution using TestNG DataProvider.

```java
@DataProvider(parallel = true)
```

---

## Execution Commands

### Run All Tests

```bash
mvn clean test
```

### Run Tagged Tests

```bash
mvn clean test -Dcucumber.filter.tags="@AssesmentRegression"
```

### Run On Chrome

```bash
mvn clean test -Dbrowser=chrome
```

### Run On Firefox

```bash
mvn clean test -Dbrowser=firefox
```

### Run In Parallel

```bash
mvn clean test -DthreadCount=4
```

---

## Key Highlights

- Selenium WebDriver Framework
- Cucumber BDD Implementation
- Page Object Model Design
- Business Layer Architecture
- Thread Safe Driver Management
- JSON Test Data Management
- Log4j2 Logging
- CSV Report Generation
- Parallel Execution Support
- Maven Build Management
- Reusable Framework Components

---

## Future Enhancements

- Extent Reports Integration
- Dynamic Runner Generation
- YAML Test Data Support
- CI/CD Integration
- Selenium Grid Execution
- Multi Module Maven Architecture

---

## Author

**Durga Pradeep Nasaka**
