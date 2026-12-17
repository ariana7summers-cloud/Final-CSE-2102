# Lab Description & Implementation Overview

## 1. Project Summary & What Was Done
* **Spring Boot Architecture & Session Management:** Configured a stateful controller using `@SessionAttributes` to track question indexes (`Count`) and correct-answer tallies across HTTP requests.
* **Thymeleaf & Bootstrap UI Integration:** Designed clean, mobile-responsive views (`home.html`, `question.html`, `result.html`, `greeting.html`) utilizing Bootstrap 5 cards, containers, and contextual color alerts.
* **Quiz Flow Control:** Implemented bounds-checking logic within the question endpoints to seamlessly transition users from the interactive True/False question loop directly to a dynamic scoring results page.
* **Useful Features Added:** Integrated performance percentage calculations and visual badge feedback on the results page alongside raw score tracking.
* **Unit Testing:** Validated model attributes, service logic, and getter/setter integrity through automated JUnit testing.

## 2. Unit and Functional Tests
* Model unit tests (`CountTests.java`, `GetQuestionTest.java`, `MyStringTest.java`, `GreetingTest.java`) verify object creation, setters, getters, and initialization logic.
* Verified execution stability by running `mvn clean test` resulting in a successful build.

## 3. How to Run the Service
1. Open your terminal and navigate into the project root folder:
   ```bash
   cd basic-quiz-server-spring-boot
Run the automated test suite:

mvn clean test

Start the Spring Boot server:

mvn spring-boot:run

Open your web browser and navigate to:

Home Page: http://localhost:8080/

Click Start Quiz to begin the interactive experience.
