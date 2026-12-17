# LAB08

## Lab 08 Changes
- Refactored quiz scoring, answer tracking, state reset, and percentage helpers into `src/controller/scoreController.js` and updated `src/components/Quiz.js` to use it instead of updating score and count directly inside the component.
- Fixed `zeroScore()` in `src/model/MyState.js` so it calls `this.setScore(0)`.
- Added a second page (`src/components/ResultsPage.js`) with navigation in `src/App.js` to display the score, percentage, answered count, and a retake option. Created the new folder.
- Added unit and functional tests for the model, controller, and quiz flow in `src/model/MyState.test.js` and updated `src/App.test.js`.

## How to Run
1. Open the `2024_simple_quiz-main` project folder in a terminal (do not include `node_modules` when zipping).
2. Run `npm install` if dependencies are not installed yet.
3. Run `npm start` to launch the app in the browser.
4. Run `CI=true npm test` (or `npm test` and press `a` if needed) to run the test suites.