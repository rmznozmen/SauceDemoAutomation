SauceDemo Automation Project
Project Overview

This project is an automated test suite for SauceDemo
, an e-commerce web application. It uses Selenium WebDriver with TestNG to automate browser actions, validate functionality, and demonstrate best practices in test automation.

Technologies Used:

Java 23

Selenium WebDriver 4.14.0

TestNG 7.8.0

Firefox Browser

Maven for dependency management

WebDriverManager for automatic browser driver management

SLF4J for logging (NOP logger in this setup)

Project Structure
saucedemo-automation/
│
├── src/main/java/pages/
│   ├── BasePage.java
│   ├── LoginPage.java
│   └── ProductsPage.java
│
├── src/test/java/tests/
│   └── AddHighestPriceItemTest.java
│
├── pom.xml
└── README.md

Page Classes Overview
1. BasePage.java

Handles common actions like clicking, typing, waiting for elements.


2. LoginPage.java

Encapsulates the login page functionality.


3. ProductsPage.java

Handles product listing, price checks, and adding to cart.

Test Classes
AddHighestPriceItemTest.java

Logs in as a standard user

Adds the highest-priced product to the cart

Validates the cart contains exactly 1 item

Demonstrates Explicit Waits for professional automation

How to Run the Tests

Clone the repository:

git clone <repository_url>
cd saucedemo-automation


Build the project with Maven:

mvn clean install


Run tests with TestNG in IntelliJ IDEA or:

mvn test

Professional Enhancements

Logging can be added using SLF4J or Log4j

Screenshots on failure for debugging

Cross-browser support (Firefox, Chrome, Edge)

Continuous Integration (CI) with Jenkins/GitHub Actions

Detailed reporting with TestNG reports or Allure

Browser & Driver Configuration

Firefox binary managed automatically via WebDriverManager

Ensure your browser version is compatible with WebDriver

SLF4J shows a warning by default since no logging implementation is added