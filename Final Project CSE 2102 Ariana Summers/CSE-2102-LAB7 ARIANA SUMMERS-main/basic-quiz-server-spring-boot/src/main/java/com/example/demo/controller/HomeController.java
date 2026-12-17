package com.example.demo.controller;

import org.springframework.stereotype.Controller; 
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.GetMapping; 
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.model.Greeting;
import com.example.demo.model.MyString;
import com.example.demo.model.GetQuestion;
import com.example.demo.model.Count;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.demo.model.questions.*;

@SessionAttributes({"count", "scoreCount"})
@Controller 
public class HomeController { 

    private static final int TOTAL_QUESTIONS = 3; // Change this if your quiz has a different number of questions!

    @GetMapping("/") 
    public String home() { 
        return "home";  // for home.html 
    } 

    @GetMapping("/greeting")
    public String greetingForm(Model model) {
        Count count = new Count();
        count.count = 1;
        model.addAttribute("greeting", new Greeting());
        model.addAttribute("count", count);
        
        return "greeting";
    }

    @PostMapping("/greeting")
    public String greetingSubmit(@ModelAttribute Greeting greeting, @ModelAttribute Count count, Model model) {
        model.addAttribute("greeting", greeting);
        model.addAttribute("count", count);
        return "result";
    }

    @GetMapping({"/get_question", "/get-question"})
    public String questionForm(Model model) {
        Count count = model.containsAttribute("count") ? (Count) model.getAttribute("count") : new Count();
        
        // Reset count and score when starting a fresh quiz
        count.count = 1;
        Count scoreCount = new Count(); 
        scoreCount.count = 0; // Tracks correct answers

        GetQuestion getQuestion = new GetQuestion();
        QuestionTrueFalse qtf = getQuestion.nextQuestion(count.getCount() - 1);
        
        if (qtf == null) {
            model.addAttribute("score", 0);
            return "result";
        }

        MyString myStringObject = model.containsAttribute("myString") ? (MyString) model.getAttribute("myString") : new MyString();
        myStringObject.setMyString(qtf.getQuestion());
        
        model.addAttribute("count", count);
        model.addAttribute("scoreCount", scoreCount);
        model.addAttribute("myString", myStringObject);

        return "question";
    }

    @PostMapping({"/get_question", "/get-question"})
    public String questionFormPOST(@ModelAttribute("count") Count count, 
                                    @ModelAttribute("scoreCount") Count scoreCount,
                                    @ModelAttribute("myString") MyString myStringObject, 
                                    @RequestParam String answer, 
                                    Model model) {
        
        GetQuestion getQuestion = new GetQuestion();
        QuestionTrueFalse qtf = getQuestion.nextQuestion(count.getCount() - 1);
        
        // Grade the answer and update score if correct
        Boolean answerBool = Boolean.valueOf(answer);
        if (qtf != null && answerBool.equals(qtf.getAnswer())) {
            System.out.println("Correct!");
            scoreCount.count = scoreCount.getCount() + 1;
        } else {
            System.out.println("Wrong!");
        }       

        // Move to next question number
        count.count = count.getCount() + 1;
        
        // If we have exceeded the total number of questions, stop and show final score!
        if (count.getCount() > TOTAL_QUESTIONS) {
            model.addAttribute("score", scoreCount.getCount()); 
            return "result";
        }
        
        // Otherwise, load the next question
        QuestionTrueFalse nextQtf = getQuestion.nextQuestion(count.getCount() - 1);
        if (nextQtf == null) {
            model.addAttribute("score", scoreCount.getCount());
            return "result";
        }
        
        myStringObject.setMyString(nextQtf.getQuestion());
        model.addAttribute("myString", myStringObject);
        model.addAttribute("count", count);
        model.addAttribute("scoreCount", scoreCount);
        
        return "question";
    }
}