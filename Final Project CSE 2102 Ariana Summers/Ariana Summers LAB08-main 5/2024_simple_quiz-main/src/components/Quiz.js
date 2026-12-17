
import React from "react";
import quizPageStyle from "../QuizPageStyle";
import my_state from "./my_state";
import my_questions from "../model/basic_questions.json";
import { recordAnswer } from "../controller/scoreController";

class Quiz extends React.Component {
  state = {
    score: my_state.getScore(),
    count: my_state.my_count || 0,
  };

  handleAnswerClick = (isCorrect) => {
    const updated = recordAnswer(my_state, isCorrect);
    this.setState({
      score: updated.score,
      count: updated.count,
    });
  };

  handleSubmit = () => {
    my_state.setScore(this.state.score);
    my_state.my_count = this.state.count;

    if (this.props.onFinishQuiz) {
      this.props.onFinishQuiz();
    } else {
      alert("Total score: " + this.state.score + "/" + this.state.count);
    }
  };

  render() {
    return (
      <div style={quizPageStyle}>
        <h1>My Questions</h1>
        <p>
          Current Score: <strong>{this.state.score}</strong> (Answered:{" "}
          {this.state.count}/{my_questions.length})
        </p>

        {my_questions.map((quest) => (
          <div id="outer-div" key={quest.id}>
            <h2>{quest.question}</h2>
            {quest.answers.map((ans, idx) => (
              <div id="mid-div" key={`${quest.id}-${idx}`}>
                <label>
                  <input
                    type="radio"
                    name={String(quest.id)}
                    onChange={() => this.handleAnswerClick(Boolean(ans.isCorrect))}
                    value={String(Boolean(ans.isCorrect))}
                  />{" "}
                  {ans.answer}
                </label>
                <br />
              </div>
            ))}
          </div>
        ))}

        <br />
        <button type="button" onClick={this.handleSubmit}>
          Done &amp; View Results
        </button>
      </div>
    );
  }
}

export default Quiz;