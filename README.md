SAUCEDEMO QA TESTING PROJECT
Manual and Automated Software Testing

==================================================
1. PROJECT OVERVIEW
==================================================

This project focuses on manual and automated testing of the SauceDemo web application.

The purpose of the project is to evaluate the application's functionality, identify defects, document bugs, and verify application behaviour across different user accounts.

The project includes:
- Manual testing
- Automated UI testing
- Test case design and execution
- Bug identification and documentation
- Data-driven testing
- Page Object Model (POM)
- TestNG test execution
- Automated screenshot capture
- Account-specific behaviour testing

Application under test:
https://www.saucedemo.com/


==================================================
2. TESTING SCOPE
==================================================

The following application areas were tested:

LOGIN
- Valid login
- Invalid username
- Invalid password
- Empty username
- Empty password
- Locked-out user behaviour
- Login validation messages

PRODUCT INVENTORY
- Product display
- Product names and descriptions
- Product prices
- Product images
- Product sorting
- Product details
- Inventory navigation

SHOPPING CART
- Adding products to the cart
- Removing products from the cart
- Cart item information
- Cart badge
- Cart navigation
- Product availability in the cart

CHECKOUT
- Checkout navigation
- Required field validation
- First name input
- Last name input
- Postal code input
- Checkout overview
- Price calculations
- Tax calculation
- Order completion
- Order confirmation

APPLICATION NAVIGATION
- Menu functionality
- All Items navigation
- About navigation
- Logout
- Direct URL access


==================================================
3. TEST ENVIRONMENT
==================================================

Operating System: Windows 11
Browser: Google Chrome
Application: SauceDemo
Testing Type: Manual and Automated UI Testing

Automation Environment:

IDE: IntelliJ IDEA 2026.2.3
Programming Language: Java
JDK: OpenJDK 27.0.1
Automation Framework: Selenium WebDriver 4.52.0
Test Framework: TestNG 7.12.0
Driver Management: WebDriverManager 6.4.0
Build Tool: Maven

Additional tools:
- Microsoft Excel
- Git and GitHub
- Chrome Developer Tools


==================================================
4. TEST ACCOUNTS
==================================================

The following SauceDemo accounts were used during testing:

standard_user
locked_out_user
problem_user
performance_glitch_user
error_user
visual_user

Password used for the test accounts: secret_sauce

Different accounts were used to investigate differences in application behaviour and identify account-specific defects.


==================================================
5. MANUAL TESTING
==================================================

Manual testing was performed to verify the functionality of the application and identify defects.

Test cases were designed, executed, and documented in an Excel workbook.

The workbook contains the following sheets:

TEST PLAN
Contains the testing objectives, scope, approach, environment, and other planning information.

TEST CASES
Contains test case IDs, descriptions, preconditions, steps, expected results, actual results, and execution status.

TEST DATA
Contains the test data used during execution.

BUG REPORTS
Contains documented defects, including bug descriptions, reproduction steps, expected results, actual results, severity, priority, and evidence.

TEST EXECUTION SUMMARY
Contains execution statistics and the overall testing results.


==================================================
6. MANUAL TEST EXECUTION SUMMARY
==================================================

Total Manual Test Cases: 87
Executed Manual Test Cases: 87
Passed: 61
Failed: 26
Blocked: 0
Not Run: 0

Pass Percentage: 70.11%

Execution Dates: 9–10 December 2026

Total Bugs Found: 18

BUG SEVERITY DISTRIBUTION

Critical: 0
High: 6
Medium: 10
Low: 2

All 18 documented bugs were marked as Open at the time of reporting.

The failed test cases were used to identify and document application defects.


==================================================
7. AUTOMATED TESTING
==================================================

Automated testing was implemented using Java, Selenium WebDriver, and TestNG.

The automation framework follows the Page Object Model (POM) design pattern.

The main objectives of automation were:
- Verify important application functionality.
- Reduce repetitive manual testing.
- Validate different user account behaviours.
- Detect defects through automated assertions.
- Capture screenshots when tests fail.


==================================================
8. AUTOMATION FRAMEWORK STRUCTURE
==================================================

The automation project is organized into separate packages:

BASE
Contains the BaseTest class responsible for WebDriver initialization, browser configuration, and test setup and teardown.

PAGES
Contains Page Object classes representing application pages and their elements.

TESTS
Contains automated TestNG test classes.

LISTENERS
Contains the TestListener class, which handles test execution events and failure reporting.

UTILITIES
Contains reusable helper classes, including ScreenshotUtil, which captures screenshots when tests fail.

The project also includes:

pom.xml
Contains Maven dependencies and project configuration.

testng.xml
Defines the TestNG test suite used to execute automated tests.

README.md
Contains project documentation.


==================================================
9. PAGE OBJECT MODEL
==================================================

The Page Object Model was used to separate page elements and page actions from test logic.

The page classes contain locators and methods used to interact with the application.

The automated tests use these page objects to perform actions and verify expected results.

This structure improves code organization, readability, and maintainability.


==================================================
10. TESTNG AND DATA-DRIVEN TESTING
==================================================

TestNG was used to organize and execute automated tests.

The project uses:
- @Test annotations
- @DataProvider
- Assertions
- Test setup and teardown
- Test listeners
- Test suite configuration

Data-driven testing was implemented to execute the same test with different user accounts.

This makes it possible to compare application behaviour without duplicating the same test logic.


==================================================
11. AUTOMATED TEST SCREENSHOTS
==================================================

A custom ScreenshotUtil class was implemented to capture screenshots when automated tests fail.

The TestListener class detects failed tests and triggers screenshot capture.

Screenshots are saved in the project's screenshots folder when capture is successful.

This provides visual evidence of failures and makes it easier to investigate defects.

Manual bug evidence was also captured separately and included in the documentation.


==================================================
12. AUTOMATED TEST EXECUTION SUMMARY
==================================================

The complete TestNG suite was executed to evaluate the automated tests across the application.

LATEST AUTOMATED EXECUTION RESULTS

Total Automated Test Executions: 37
Passed: 30
Failed: 7
Skipped: 0

Pass Percentage: 81.08%

Execution Date: 11 December 2026

FAILED AUTOMATED TESTS

The following tests failed during the latest execution:

1. verifyPriceSorting — problem_user
2. verifyPriceSorting — visual_user
3. verifyProblemUserProductDetails
4. verifyProductImagesAreUnique — problem_user
5. verifyAboutNavigationForProblemUser
6. verifyAllProductsCanBeAddedToCart
7. verifyProblemUserCanEnterLastName

The failures indicate differences between expected and actual application behaviour for the tested scenarios.

The automated results are separate from the manual test execution statistics.


==================================================
13. ACCOUNT-SPECIFIC AUTOMATED TESTING
==================================================

An additional testing scenario was implemented to investigate differences between standard_user and problem_user.

The same automated test was executed against both accounts.

TEST NAME:
verifyProductImagesAreUnique

TEST OBJECTIVE:
Verify that all six products displayed in the inventory have unique product image sources.

STANDARD_USER

Account: standard_user
Expected Result: 6 unique product images
Actual Result: 6 unique product images
Test Result: PASS

PROBLEM_USER

Account: problem_user
Expected Result: 6 unique product images
Actual Result: 1 unique image source
Test Result: FAIL

RESULT:

The same automated test passed when executed with standard_user and failed when executed with problem_user.

This confirmed an account-specific application defect involving product images.

The test demonstrates how automated testing can identify differences in application behaviour between user accounts.

The failure also provides automated evidence for an already documented manual testing finding.

This additional test was implemented as part of the project to demonstrate regression testing and account-specific defect detection.

These two account-specific executions are included in the overall automated execution total of 37.


==================================================
14. BUG REPORTING
==================================================

Defects identified during manual testing were documented in the Bug Reports sheet.

Each bug report includes relevant information such as:

- Bug ID
- Bug Title
- Related Test Cases
- Module
- Environment
- Preconditions
- Steps to Reproduce
- Expected Result
- Actual Result
- Severity
- Priority
- Evidence
- Status

Screenshots were captured to provide supporting evidence for reported defects.

A total of 18 defects were documented during manual testing.

Automated test failures were also used to verify several of the observed application issues.


==================================================
15. PROJECT RESULTS
==================================================

The project resulted in:

MANUAL TESTING
- 87 manually designed and executed test cases.
- 61 passed manual test cases.
- 26 failed manual test cases.
- 18 documented application defects.

AUTOMATED TESTING
- 37 automated test executions.
- 30 passed automated test executions.
- 7 failed automated test executions.
- 81.08% automated pass percentage.
- Selenium WebDriver automation using Java.
- Page Object Model implementation.
- TestNG test suite configuration.
- Data-driven testing with multiple user accounts.
- Automated assertions and failure reporting.
- Test listener implementation.
- Automatic failure screenshot capture.
- Account-specific automated defect verification.

The account comparison demonstrated that the same automated test can produce different results depending on the user account.


==================================================
16. PROJECT STRUCTURE
==================================================

SauceDemo_QA_Project
|
|-- Documentation
|   |
|   |-- SauceDemo_Testing.xlsx
|   |
|   |-- Bug Screenshots
|
|-- SauceDemoAutomation
    |
    |-- SauceDemoAutomation
        |
        |-- src
        |   |
        |   |-- main
        |   |   |-- java
        |   |       |-- Base
        |   |       |-- Pages
        |   |       |-- Utilities
        |   |
        |   |-- test
        |       |-- java
        |           |-- Tests
        |           |-- Listeners
        |
        |-- screenshots
        |
        |-- pom.xml
        |-- testng.xml
        |-- README.md
        |-- .gitignore


==================================================
17. HOW TO RUN THE AUTOMATED TESTS
==================================================

REQUIREMENTS

- Java JDK
- IntelliJ IDEA or another Java IDE
- Maven
- Google Chrome

RUNNING THROUGH INTELLIJ IDEA

1. Open the SauceDemoAutomation Maven project.
2. Allow Maven to load the project dependencies.
3. Locate the testng.xml file.
4. Right-click testng.xml.
5. Select Run.

The configured TestNG suite will execute the tests included in the suite.

RUNNING THROUGH MAVEN

Open a terminal in the Maven project directory and execute:

mvn test

Test results and failure screenshots can be reviewed after execution.


==================================================
18. PROJECT STATUS
==================================================

Manual testing: Completed
Manual test documentation: Completed
Bug reporting: Completed
Selenium automation: Implemented
Page Object Model: Implemented
TestNG configuration: Implemented
Data-driven testing: Implemented
Test listener: Implemented
Automatic failure screenshots: Implemented
Account-specific automated testing: Completed
Full automated test suite execution: Completed

The project combines manual testing documentation with automated UI testing and defect verification.


==================================================
19. CONCLUSION
==================================================

This project provided practical experience in software quality assurance through manual and automated testing.

It covered test planning, test case design, test execution, defect identification, bug reporting, Selenium automation, Java programming, TestNG, and the Page Object Model.

The account-specific testing scenario further demonstrated the importance of testing application behaviour across different user accounts.

The project serves as a practical QA portfolio project demonstrating both manual testing skills and automated UI testing knowledge.


==================================================
END OF README
==================================================
