# MakeMyTrip Selenium Automation Framework

This project automates MakeMyTrip flight search scenarios using Selenium WebDriver, TestNG, Maven, and Java. It demonstrates:
- Page Object Model (POM) with Page Factory
- Data-Driven, Keyword-Driven, and BDD (Cucumber) frameworks
- HTML and Log4j reporting
- All important Selenium features

## Structure
- `src/main/java/com/makemytrip/pages`: Page Objects
- `src/test/java/com/makemytrip/tests`: TestNG and Cucumber tests
- `src/test/resources/testdata`: Data files (Excel/CSV)
- `src/test/resources/keywords`: Keyword-driven test data

## How to Run
1. Install dependencies: `mvn clean install`
2. Run tests: `mvn test`
3. Reports: Check `target/` for HTML and Log4j reports

## Scenarios Covered
- SpiceJet, Indigo, AkasaAir flight search (round trip, non-stop, senior citizen, etc.)

## Requirements
- Java 8+
- Maven
- Chrome browser

---
For more details, see the code and test files.
