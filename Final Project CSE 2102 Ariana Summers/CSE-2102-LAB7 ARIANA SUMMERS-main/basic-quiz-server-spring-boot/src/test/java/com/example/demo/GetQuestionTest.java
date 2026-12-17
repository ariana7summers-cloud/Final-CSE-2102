package com.example.demo;

import org.junit.jupiter.api.Test;
import com.example.demo.model.GetQuestion;
import com.example.demo.model.questions.QuestionTrueFalse;
import static org.junit.jupiter.api.Assertions.*;

class GetQuestionTest {

    @Test
    void testNextQuestion() {
        GetQuestion getQuestion = new GetQuestion();
        QuestionTrueFalse question = getQuestion.nextQuestion(0);
        assertNotNull(question);
    }
}