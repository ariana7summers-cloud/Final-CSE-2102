import React from "react";
import quizPageStyle from "../QuizPageStyle";
import my_state from "./my_state";
import my_questions from "../model/basic_questions.json";
import {
    calculatePercentage,
    resetQuizState,
} from "../controller/scoreController";

function ResultsPage({ onRetakeQuiz, onBackToQuiz }) {
    const score = my_state.getScore();
    const answeredCount = my_state.my_count || 0;
    const totalQuestions = my_questions.length;
    const percentage = calculatePercentage(score, totalQuestions);

const handleRetake = () => {
    resetQuizState(my_state);
    if (onRetakeQuiz) {
        onRetakeQuiz();
    }
};
return (
    <div style={quizPageStyle}>
      <div
        style={{
          maxWidth: "600px",
          margin: "24px auto",
          padding: "24px",
          borderRadius: "10px",
          backgroundColor: "#ffffff",
          color: "#111111",
          boxShadow: "0 2px 10px rgba(0, 0, 0, 0.12)",
        }}
      >
        <h1>Quiz Results</h1>
        <p>
          <strong>Score:</strong> {score} / {totalQuestions} ({percentage}%)
        </p>
        <p>
          <strong>Questions Answered:</strong> {answeredCount} / {totalQuestions}
        </p>

        <div style={{ display: "flex", gap: "12px", marginTop: "20px" }}>
          <button type="button" onClick={handleRetake}>
            Try Again
          </button>
          {onBackToQuiz && (
            <button type="button" onClick={onBackToQuiz}>
              Back to Quiz
            </button>
          )}
        </div>
      </div>
    </div>
  );
}
export default ResultsPage;