
SAUCEDEMO QA PORTFOLIO PROJECT
========================================

MANUAL TESTING | AUTOMATED UI TESTING
JAVA | SELENIUM WEBDRIVER | TESTNG | POM


1. PROJECT OVERVIEW
----------------------------------------

This repository contains a QA testing project based on the SauceDemo e-commerce application.

The project combines manual software testing and automated UI testing to evaluate application functionality, identify defects, verify user workflows, and investigate differences in behaviour across multiple user accounts.

The repository includes:

- Manual testing documentation
- Test plans and test cases
- Test data
- Bug reports and execution summaries
- Screenshots and defect evidence
- Java-based Selenium automation framework
- Automated test execution using TestNG

Application Under Test:
https://www.saucedemo.com/


2. REPOSITORY STRUCTURE
----------------------------------------

SauceDemo_QA_Project
|
|-- SauceDemoAutomation
|   |
|   |-- .idea
|   |-- .mvn
|   |-- screenshots
|   |
|   |-- src
|   |   |
|   |   |-- main
|   |   |
|   |   |-- test
|   |       |
|   |       |-- java
|   |           |
|   |           |-- Base
|   |           |   |-- BaseTest.java
|   |           |
|   |           |-- Listeners
|   |           |   |-- TestListener.java
|   |           |
|   |           |-- Pages
|   |           |   |-- BasePage.java
|   |           |   |-- CartPage.java
|   |           |   |-- CheckoutPage.java
|   |           |   |-- InventoryPage.java
|   |           |   |-- LoginPage.java
|   |           |   |-- ProductPage.java
|   |           |
|   |           |-- Tests
|   |           |   |-- AccountBehaviourTest.java
|   |           |   |-- BugDetectionTest.java
|   |           |   |-- CartTest.java
|   |           |   |-- CheckoutTest.java
|   |           |   |-- InventoryTest.java
|   |           |   |-- LoginTest.java
|   |           |   |-- NavigationTest.java
|   |           |   |-- ProductTest.java
|   |           |
|   |           |-- Utilities
|   |               |-- ScreenshotUtil.java
|   |
|   |-- target
|   |-- .gitignore
|   |-- pom.xml
|   |-- testng.xml
|
|-- screenshots
|-- README.md
|-- SauceDemo_Testing.xlsx


3. TOOLS AND TECHNOLOGIES
----------------------------------------

Java
Selenium WebDriver 4.52.0
TestNG 7.12.0
WebDriverManager 6.4.0
Apache POI 6.0.0
Maven
IntelliJ IDEA 2026.2.3
Google Chrome
Microsoft Excel
Git and GitHub


4. TEST ENVIRONMENT
----------------------------------------

Operating System: Windows 11
Browser: Google Chrome 159
IDE: IntelliJ IDEA 2026.2.3
Java: OpenJDK 27
Selenium WebDriver: 4.52.0
TestNG: 7.12.0


5. TEST ACCOUNTS
----------------------------------------

standard_user
Standard application functionality.

locked_out_user
Login restrictions and authentication.

problem_user
Functional defects and inconsistent behaviour.

performance_glitch_user
Performance-related behaviour.

error_user
Error-related application behaviour.

visual_user
Visual and interface behaviour.


6. MANUAL TESTING
----------------------------------------

Testing Scope:

- Login and authentication
- Product inventory
- Product information and details
- Adding products to the shopping cart
- Removing products from the shopping cart
- Cart navigation
- Checkout information
- Checkout validation
- Order completion
- Product sorting
- Menu navigation
- Account-specific behaviour
- Interface consistency


MANUAL TEST EXECUTION SUMMARY

Execution Period: December 9-10, 2026

Total Test Cases: 87
Executed: 87
Passed: 61
Failed: 26
Blocked: 0
Not Executed: 0
Pass Rate: 70.11%


DEFECT SUMMARY

Total Documented Defects: 18

Critical: 0
High: 6
Medium: 10
Low: 2

All 18 documented defects remained open at the
time of reporting.


7. AUTOMATED UI TESTING
----------------------------------------

The automation framework was developed using Java,
Selenium WebDriver, and TestNG.

The framework follows the Page Object Model (POM)
design pattern.

AUTOMATED TEST COVERAGE

- Login tests
- Inventory tests
- Cart tests
- Checkout tests
- Navigation tests
- Product tests
- Bug detection tests
- Account behaviour tests


AUTOMATED EXECUTION SUMMARY

Execution Date: December 23, 2026

Total Test Executions: 37
Passed: 29
Failed: 8
Skipped: 0
Pass Rate: 78.38%

The total represents individual test executions,
including data-driven executions.


8. FAILED TEST ANALYSIS
----------------------------------------

AUTOMATION STABILITY ISSUE

verifyContinueShoppingReturnsToInventory

A stale element reference occurred during inventory
page verification following navigation.


APPLICATION BEHAVIOUR FINDINGS

1. verifyAboutNavigationForProblemUser

About navigation did not complete as expected for
problem_user.

2. verifyAllProductsCanBeAddedToCartForProblemUser

Not all six products could be added to the cart.

3. verifyProblemUserCanEnterCheckoutLastName

The last-name field did not retain the entered value.

4. verifyAllProductImagesAreUnique

problem_user displayed repeated product images.

5. verifyPriceSortingForDifferentAccounts

Price sorting did not work as expected for problem_user.

6. verifyPriceSortingForDifferentAccounts

Price sorting did not work as expected for visual_user.

7. verifyProblemUserProductDetailsMatchSelectedProduct

Displayed product details did not match the selected
product.

These failures were retained as test findings rather
than removed to artificially increase the pass rate.


9. AUTOMATION FRAMEWORK ARCHITECTURE
----------------------------------------

BASE PACKAGE

BaseTest.java

Responsible for browser setup, Chrome configuration,
application launch, page object initialisation,
test setup, and teardown.


PAGES PACKAGE

BasePage.java
Contains shared WebDriver functionality and reusable
explicit wait methods.

LoginPage.java
Handles login page elements and interactions.

InventoryPage.java
Handles product inventory and product listing.

ProductPage.java
Handles individual product details.

CartPage.java
Handles shopping cart interactions.

CheckoutPage.java
Handles checkout functionality.

MenuPage.java
Handles menu and navigation interactions.


TESTS PACKAGE

Contains the automated TestNG test classes:

LoginTest
InventoryTest
CartTest
CheckoutTest
NavigationTest
ProductTest
BugDetectionTest
AccountBehaviourTest


UTILITIES PACKAGE

ScreenshotUtil.java

Provides reusable screenshot functionality.


LISTENERS PACKAGE

TestListener.java

Handles TestNG execution events and supports
test reporting and failure handling.


MAVEN CONFIGURATION

pom.xml

Manages project dependencies and build configuration.


TESTNG CONFIGURATION

testng.xml

Defines the automated test suite and the test classes
included in execution.


10. CROSS-ACCOUNT TESTING
----------------------------------------

Product image validation demonstrated differences
between account types.

standard_user

Expected: 6 unique product images
Observed: 6 unique product images
Result: PASS


problem_user

Expected: 6 unique product images
Observed: 1 unique product image
Result: FAIL


Other account-specific findings involved product
navigation, cart functionality, checkout input
handling, and price sorting.


11. TEST DOCUMENTATION AND EVIDENCE
----------------------------------------

SAUCEDEMO_TESTING.XLSX

The Excel workbook contains five worksheets:

1. Test Plan
2. Test Cases
3. Test Data
4. Bug Reports
5. Test Execution Summary


SCREENSHOTS

The main screenshots folder contains visual evidence
collected during manual testing and defect investigation.

The SauceDemoAutomation/screenshots folder contains
screenshots generated during automated test execution.


12. RUNNING THE AUTOMATED TESTS
----------------------------------------

Prerequisites:

- Java Development Kit
- IntelliJ IDEA or another Java IDE
- Google Chrome
- Maven dependencies configured in pom.xml

Execution:

1. Open the SauceDemoAutomation folder in IntelliJ IDEA.
2. Allow Maven to resolve project dependencies.
3. Open testng.xml.
4. Run the TestNG suite.


13. CONCLUSION
----------------------------------------

This project demonstrates practical experience in
manual software testing, automated UI testing,
test case design, defect reporting, test execution,
and framework development.

The combination of manual and automated testing
helped identify functional inconsistencies and
investigate application behaviour across multiple
user accounts.

The Selenium framework demonstrates the use of
the Page Object Model, centralised browser setup,
reusable explicit waits, and TestNG.

The project also demonstrates the importance of
accurate test reporting, retaining meaningful
failures, and supporting defect findings with
reproducible evidence.


SKILLS DEMONSTRATED
----------------------------------------

Manual Software Testing
Automated UI Testing
Test Planning
Test Case Design
Test Execution
Bug Reporting
Defect Analysis
Java Programming
Selenium WebDriver
TestNG
Page Object Model
Data-Driven Testing
Maven
Excel Test Documentation
Git and GitHub
