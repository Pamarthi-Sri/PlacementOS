package com.srilakshmi.placementtracker.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.srilakshmi.placementtracker.model.Question;

@Service
public class QuestionService {
    private List<Question> questions=new ArrayList<>();
    public List<Question> getQuestions(){
        return questions;
    }
    public String addQuestion(Question question){
        
    questions.add(question);
        return "Question Added Successfully";
    }

    public String deleteQuestion(int id) {

        for (Question question : questions) {

            if (question.getId() == id) {

                questions.remove(question);

                return "Question Deleted Successfully";
            }
        }

        return "Question Not Found";
    }
}
