# Lab Report 2: Pizza Factory Pattern

## 1. Lab Objective
The objective of this lab is to build a pizza factory in Java using the Factory design pattern. The system creates an interesting scenario for running a pizza store that orders and processes different pizza varieties (Cheese, Greek, Pepperoni, and Gluten Free). Additional requirements include implementing the Liskov Substitution Principle, defining and running JUnit 4 unit tests, and adhering to strict software engineering standards.

## 2. The Design and Architecture 
The solution is structured around object-oriented principles and decoupled architecture:
- **`Pizza` (Interface):** Defines the core behavior contract for all pizzas (`prepare()`, `bake()`, `cut()`, and `box()`).
- **Concrete Pizzas (`Cheese`, `Greek`, `Pepperoni`, `GlutenFreePizza`):** Implement the `Pizza` interface, providing specific text outputs for each pizza type.
- **`PizzaFactory` (Creator):** Encapsulates object creation logic. Based on the string input passed to `createPizza()`, it instantiates and returns the corresponding concrete pizza object.
- **`PizzaStore` (Client):** Consumes the `PizzaFactory` to process customer orders without needing to know the exact instantiation details of individual pizza classes.

## 3. Notable Implementation Details 
- **Factory Pattern:** Centralizes object creation in `PizzaFactory`. If a new pizza type is added in the future, changes are isolated strictly to the factory and the new class, protecting the rest of the codebase from modification.
- **Liskov Substitution Principle (LSP):** The `PizzaStore` and `PizzaFactory` interact with objects entirely through the `Pizza` interface type. Any concrete pizza implementation can seamlessly replace the base type without breaking application logic or expecting behavior.

## 4. Test Strategy and Mention Edge Cases
The test strategy utilizes **JUnit 4** (`PizzaTest.java`) to validate both expected functionality and error handling:
- **Valid Creation Tests:** Verified that requesting `"cheese"` or `"glutenfree"` successfully returns non-null instances of their respective classes.
- **Edge Case (Invalid Input):** Tested passing an invalid/unknown pizza type (e.g., `"chocolatepizza"`) to ensure the factory safely throws an `IllegalArgumentException` rather than crashing unexpectedly.

## 5. Your Conclusion Including a Brief Analysis of Your Solution
The implemented solution successfully achieves all lab requirements. By decoupling object creation from the `PizzaStore` using the Factory pattern, the architecture becomes highly extensible and maintainable. Unit tests confirm that the factory behaves robustly under both normal operations and edge-case invalid inputs.

---

## AI Usage Disclosure

### 1. AI System Used
- **Google Gemini** was used as the AI system.

### 2. AI Prompts Supplied
The user supplied prompts asking for structural guidance, code generation for the Java Factory pattern classes, unit tests, and assistance in formatting the required markdown reports (`README.md` and `LAB_REPORT.md`).

### 3. AI-Generated Code and Text
- **Generated Code:** The entirety of the Java code (`PizzaFactory.java`, `PizzaStore.java`, and `PizzaTest.java`) was generated via AI prompts to help establish the architecture since the developer was new to Java.
- **Generated Text:** The structure and text for`LAB_REPORT.md` were drafted with AI assistance to meet all academic submission criteria.