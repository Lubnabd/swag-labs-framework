# Swag Labs Selenium and TestNG Automation Framework

1. Project Overview

This project is an automated UI testing framework for Swag Labs. It covers login validation, product catalog verification, product sorting, shopping cart operations and the checkout process.

The framework follows the Page Object Model to separate page interactions from test logic. It also supports data-driven testing, parallel execution, failure screenshots, Allure reporting and automated execution through Jenkins.

2. Technologies Used

Technology

Purpose

Java 21

Programming language

Selenium WebDriver 4.54.0

Browser automation

TestNG 7.12.0

Test execution and assertions

Maven

Dependency management and build execution

Maven Surefire 3.5.6

Running automated tests

Allure TestNG 2.29.1

Test reporting

Jenkins

Continuous integration

Git and GitHub

Version control

SourceTree

Branch management and merge conflict resolution

3. Prerequisites

JDK 21

Apache Maven

Google Chrome or Microsoft Edge

Git

Jenkins with the required plugins for pipeline execution and Allure reporting

4. Project Structure

Package or file

Responsibility

config

Application and execution configuration

model

Product data model

utils

Price parsing and rounding

factory

Browser driver creation

pages

Page objects, locators and page interactions

base

Browser setup and teardown

data

Expected values and data providers

listeners

Failure screenshots

tests

Login, products, cart and checkout tests

testng.xml

Full test suite

testng-smoke.xml

Smoke test suite

testng-parallel.xml

Parallel test suite

Jenkinsfile

Jenkins pipeline definition

docs

Screenshots and execution evidence

5. Running the Tests

All Maven commands should be executed from the project root directory containing pom.xml.

Full Test Suite

With the browser visible:

mvn clean test

In headless mode:

mvn clean test "-Dheadless=true"

Smoke Test Suite

mvn clean test "-DsuiteXmlFile=testng-smoke.xml" "-Dheadless=true"

Parallel Test Suite

mvn clean test "-DsuiteXmlFile=testng-parallel.xml" "-Dheadless=true"

The parallel suite uses three threads. ThreadLocal is used to maintain a separate WebDriver instance for each execution thread.

Browser Configuration

Google Chrome is the default browser. Microsoft Edge can be selected using the browser system property.

mvn clean test "-Dbrowser=edge" "-Dheadless=true"

Expected Test Results

Suite

Total

Passed

Failed

Full

17

16

1

Smoke

3

3

0

Parallel

17

16

1

The expected failure is caused by an existing product image defect when logging in as problem_user.

6. Allure Reporting

After executing a test suite, the Allure report can be opened using:

mvn allure:serve

The report includes test results, execution steps, assertion failure messages and screenshots attached automatically when tests fail.

Allure results are stored in target/allure-results.

Execution screenshots are available in the docs directory.

7. Jenkins Pipeline

The Jenkins pipeline is configured using Pipeline script from SCM, with GitHub as the source repository and main as the selected branch.

The pipeline supports three parameters:

SUITE: testng.xml, testng-smoke.xml or testng-parallel.xml.

BROWSER: chrome or edge.

HEADLESS: true or false.

The pipeline checks out the repository, compiles the project, executes the selected tests and publishes the test results and Allure report.

Jenkins Execution Results

Suite

Build Status

Full

UNSTABLE

Smoke

SUCCESS

Parallel

UNSTABLE

The full and parallel suites are unstable because they detect the known product image defect.

Jenkins Evidence

Build history

Full suite execution

Smoke suite execution

Parallel suite execution

Jenkins Allure report

8. Git Merge Conflict

A deliberate merge conflict was created using two branches from the same main branch:

feature/readme-conflict-a

feature/readme-conflict-b

Both branches modified line 1 of README.md. The first branch changed the title to emphasize Selenium, while the second branch changed it to emphasize TestNG.

After merging branch A into main, main was merged into branch B using SourceTree. This generated a conflict because both branches modified the same line.

The conflict was resolved manually by combining both titles into "Swag Labs Selenium and TestNG Automation Framework". The file was marked as resolved in SourceTree, committed, pushed and merged into main through a pull request.

Merge Conflict Evidence

Merge conflict

Conflict resolution

9. Answers

Q1. Title: Duplicate product images displayed for problem_user

Steps to reproduce: Open Swag Labs, log in using problem_user and the password secret_sauce, then inspect the six product images on the inventory page.

Expected result: Each product should display its own distinct image.

Actual result: Multiple products display the same image source, causing the productImages test to fail.

Q2. I temporarily changed the expected price of Sauce Labs Backpack from $29.99 to $99.99 and executed catalogMatches using SoftAssert. SoftAssert collected the price mismatch and reported it through assertAll(), while normal Assert stopped the test immediately at the failed price assertion on line 63.

Both executions reported one failed test, and the original price and SoftAssert implementation were restored after the experiment.

Evidence:

SoftAssert experiment

Normal Assert experiment

Q3. ThreadLocal allows each execution thread to maintain its own WebDriver instance during parallel testing. Without it, multiple tests could share the same browser instance, interfere with each other's actions or close a browser that another test is still using.

Q4. Only the login button locator in LoginPage.java needs to be updated. Since the tests interact with the login page through its public methods rather than accessing the locator directly, the test classes do not need to be modified.

Q5. A yellow build indicates that the pipeline completed but one or more tests failed, making the build unstable. A red build indicates a pipeline failure, such as a compilation error or an unsuccessful build step that prevents normal completion.

Q6. Pipeline script from SCM allows Jenkins to retrieve the Jenkinsfile directly from the GitHub repository. This keeps the pipeline configuration under version control alongside the project code and allows changes to be reviewed and maintained through Git branches and pull requests.