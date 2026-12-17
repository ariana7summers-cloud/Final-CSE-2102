import React, { useState } from "react";
import "./App.css";
import Quiz from "./components/Quiz";
import ResultsPage from "./components/ResultsPage";

function App() {
  const [page, setPage] = useState("quiz");

  return (
    <div className="App">
      <nav
        style={{
          padding: "10px 16px",
          backgroundColor: "#16324f",
          display: "flex",
          gap: "10px",
        }}
      >
        <button type="button" onClick={() => setPage("quiz")}>
          Quiz
        </button>
        <button type="button" onClick={() => setPage("results")}>
          Results
        </button>
      </nav>

      {page === "quiz" ? (
        <Quiz onFinishQuiz={() => setPage("results")} />
      ) : (
        <ResultsPage
          onRetakeQuiz={() => setPage("quiz")}
          onBackToQuiz={() => setPage("quiz")}
        />
      )}
    </div>
  );
}

export default App;