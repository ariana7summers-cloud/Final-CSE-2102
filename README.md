# Final-CSE-2102
# CSE 2102 – Introduction to Software Engineering (Final Project)

**Student:** Ariana Summers  
**Course:** CSE 2102 – Fall 2026  

This repository bundles all completed lab projects for CSE 2102, along with architecture diagrams, design pattern discussions, `.gitignore` configurations, and unit/functional tests for each system. *(Note: Lab 1 is not included due to an excused absence.)*

## Repository Index

| Lab | Folder | Architecture / Pattern | Description |
| :--- | :--- | :--- | :--- |
| **Lab 02** | `CSE-2102-LAB2-02-main` | Simple Factory Pattern | Java pizza ordering system using `PizzaFactory` to decouple `PizzaStore` from concrete `Pizza` implementations (`Cheese`, `GlutenFree`, `Greek`, `Pepperoni`), tested with JUnit. |
| **Lab 03** | `Ariana Summers Lab 3...` | Maven Build Architecture | Migrated the Lab 02 Pizza Factory project into a standard Maven directory structure with `pom.xml`, JUnit 4 testing, and `exec-maven-plugin`. |
| **Lab 04** | `CSE2102-LAB4-Ariana Summers` | Client–Server REST API (Flask) | Python Flask web service exposing prime checking (`is_prime`) and prime factorization (`trial_division`) via a `POST /factor` JSON endpoint, with `unittest` coverage. |
| **Lab 05** | `CSE2102-LAB5-main` | Publish–Subscribe (Pub-Sub) + REST | Python Flask publisher server managing subscriber registration, listing, deletion, and subject update broadcasts over REST endpoints, tested with `test_app.py`. |
| **Lab 06** | `CSE-2102-LAB6-main` | Spring Boot REST Controller | Java Spring Boot service (`MainController`) implementing REST endpoints including `/`, `/say-hi-back`, `/email-address-valid`, and `/password-quality`, tested with JUnit 5 and `MockMvc`. |
| **Lab 07** | `CSE-2102-LAB7...` | MVC (Spring Boot + Thymeleaf) | Server-side quiz web application separating Java model POJOs, `HomeController` session state, and Thymeleaf HTML templates, with unit tests for the model layer. |
| **Lab 08** | `Ariana Summers LAB08-main 5` | MVC (React) | React quiz application refactored with `src/controller/scoreController.js`, a fixed `zeroScore()` in `MyState.js`, a new `ResultsPage.js` view with navigation, and unit/functional tests. |

## Architecture Diagrams
Architecture diagrams for each lab are included in the root directory as:
- `Lab 2 Diagram` – Factory Pattern + Store Client
- `Lab 3 Diagram` – Maven Build & Project Architecture
- `Lab 04 Diagram` – Flask Web Service & Factorization Architecture
- `Lab 05 Diagram.jpeg` – Pub-Sub REST Server Architecture
- `Lab 6 Diagram.jpeg` – Spring Boot REST Controller Architecture
- `Lab 7 Diagram.jpeg` – Thymeleaf Quiz MVC Architecture
- `Lab 8 Diagram` – React Quiz MVC Architecture & Navigation

## How to Run Individual Labs
Each lab folder contains its own `README.md` with specific build, run, and test instructions:
- **Java / Maven labs (Labs 02, 03, 06, 07):** Use `mvn clean compile`, `mvn test`, and `mvn exec:java` (or `mvn spring-boot:run` for Spring Boot apps).
- **Python / Flask labs (Labs 04, 05):** Install dependencies with `pip install flask` (or `pip install -r requirements.txt`), run `app.py`, and execute unit tests with `python3 -m unittest`.
- **React lab (Lab 08):** Run `npm install`, `npm start` to launch the app, and `CI=true npm test` to run unit and functional tests.

## Video Overview
- A short repository overview video (`<= 3 minutes`) is included with this submission.