# Amazon Automation Framework

## Overview
This project is a Selenium automation framework built using Java, Maven, TestNG, and Page Object Model (POM). It automates the Amazon purchase flow up to the UPI payment page.

## Tech Stack
- Java
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model (POM)

## Features
- Login automation
- Product search
- Product selection
- Buy Now flow
- UPI payment selection
- Explicit waits
- JavaScriptExecutor for dynamic elements

## Project Structure

```
src
├── main
│   └── java
│       └── pages
│           ├── LandingPage.java
│           ├── LoginPage.java
│           ├── SearchPage.java
│           ├── ProductPage.java
│           └── PaymentPage.java
│
└── test
    └── java
        └── tests
            └── AmazonTest.java
```

## How to Run

1. Clone the repository.
2. Open the project in VS Code or Eclipse.
3. Install Maven dependencies.
4. Execute the TestNG test.

```bash
mvn test
```