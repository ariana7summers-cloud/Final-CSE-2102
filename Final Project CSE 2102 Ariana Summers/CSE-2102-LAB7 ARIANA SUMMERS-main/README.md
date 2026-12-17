# CSE-2102-LAB7
# Spring Boot Interactive Quiz Server

An interactive web application built with **Spring Boot**, **Thymeleaf**, and **Bootstrap 5** that delivers a dynamic True/False quiz experience with session tracking and scoring features.

## Features
* **Interactive UI:** Clean, modern, mobile-responsive layout styled with Bootstrap 5 cards and alert components.
* **Session-Managed Quiz Flow:** Seamlessly tracks user progress and question sequences using Spring `@SessionAttributes`.
* **Dynamic Scoring & Results:** Calculates final scores and performance percentages upon completing the quiz.
* **Automated Testing:** Verified model units and service integrity using Maven and JUnit.

## Prerequisites
* Java 17 or higher
* Apache Maven

## How to Run
1. Clone or open the repository folder:
   ```bash
   cd basic-quiz-server-spring-boot

   Open your terminal and navigate into the project subdirectory:

Bash
cd basic-quiz-server-spring-boot
Run the automated test suite to ensure all unit tests pass:

Bash
mvn clean test
Start the Spring Boot application locally:

Bash
mvn spring-boot:run
Open your web browser and navigate to:

Home Page: http://localhost:8080/

Click Start Quiz to step through the interactive questions and view your final score percentage on the results page.

4. Video Recording Guidance (for Requirement #3)
Since you are on macOS, you can easily record your screen to demonstrate your service working:

Press Command + Shift + 5 on your keyboard to open the built-in macOS screen recording toolbar.

Select Record Entire Screen or Record Selected Portion (framing your browser window showing http://localhost:8080/).

Click Record, click through the Home page, click Start Quiz, answer a few True/False questions, and show the final score result page and restart button.

Press Command + Control + Esc (or click the stop icon in the menu bar) to finish recording and save your video file for submission.

5. Professional README.md File
Create a README.md file in your root folder (basic-quiz-server-spring-boot/README.md) containing:

Markdown
# Spring Boot Interactive Quiz Server

An interactive web application built with **Spring Boot**, **Thymeleaf**, and **Bootstrap 5** that delivers a dynamic True/False quiz experience with session tracking and scoring features.

## Features
* **Interactive UI:** Clean, modern, mobile-responsive layout styled with Bootstrap 5 cards and alert components.
* **Session-Managed Quiz Flow:** Seamlessly tracks user progress and question sequences using Spring `@SessionAttributes`.
* **Dynamic Scoring & Results:** Calculates final scores and performance percentages upon completing the quiz.
* **Automated Testing:** Verified model units and service integrity using Maven and JUnit.

## Prerequisites
* Java 17 or higher
* Apache Maven

## How to Run
1. Clone or open the repository folder:
   ```bash
   cd basic-quiz-server-spring-boot
Run tests:

Bash
mvn clean test
Start the application:

Bash
mvn spring-boot:run
Access the app in your browser at: http://localhost:8080/