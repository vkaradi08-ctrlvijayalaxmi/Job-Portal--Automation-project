# Job Portal Automation Testing System

A Java + Selenium WebDriver + TestNG + Maven demonstration project. It tests a small local CareerConnect job-portal demo page included in the project with 11 TestNG test methods.

## Features covered
- Valid candidate login
- Invalid candidate login
- Job keyword search
- Job application confirmation
- Empty login validation
- Search for QA Automation Tester
- Search for Python Intern
- Search with no matching results
- Blank search returns all jobs
- Apply to QA and Python listings

## Requirements
- JDK 17 or later
- Maven 3.8+
- Google Chrome or Chromium
- Internet access on first dependency/driver resolution

## Run on a computer
1. Extract the ZIP.
2. Open the extracted folder in an IDE as an existing Maven project.
3. Ensure JDK 17+ and Chrome are installed.
4. In a terminal opened at the project root, run: `mvn clean test`
5. TestNG/Surefire reports are created under `target/surefire-reports`.

Selenium Manager attempts to locate/download a compatible ChromeDriver. A managed or restricted computer may require a preinstalled driver or network permissions.

## Android limitation
This project can be stored and edited on Android, but a normal Android phone browser cannot run the desktop ChromeDriver-based Selenium tests directly. Use a trusted cloud development environment with a Linux browser, or borrow a computer to execute the tests.

## Demo credentials
Email: candidate@test.com
Password: Test@123

These credentials are only for the included local demo page. They are not real user credentials.

## Important academic note
The source code and demo page are supplied as a starter project. Do not report tests as passed until you have actually run them and checked the generated report. Replace sample student/institution details in the report and presentation.
