# Lab Report 3: Pizza Factory Pattern


## Overview
For Lab 3, the objective was to migrate the existing Pizza Factory application from Lab 2 into a standard Maven project structure, utilizing build automation, dependency management, and execution plugins.

## What Was Done
1. **Maven Project Configuration:** Created a root-level `pom.xml` file defining the project model, compiler source/target versions (Java 11), the JUnit 4 dependency, and the `exec-maven-plugin` configured to run `p.PizzaStore`.
2. **Standard Directory Reorganization:** Re-structured the codebase into the Maven standard directory layout:
   - Source code placed under `src/main/java/p/`
   - Unit tests placed under `src/test/java/p/`
3. **Package Integration:** Declared `package p;` across all Java files (`Pizza.java`, concrete pizza implementations, `PizzaFactory`, `PizzaStore`, and `PizzaTest`) to align with Maven's namespace rules.
4. **Build, Test, and Execution:** Verified that the project successfully executes via standard Maven lifecycle commands:
   - `mvn clean compile` to clean and build
   - `mvn test` to run the JUnit 4 test suite
   - `mvn exec:java` to execute the application main class
