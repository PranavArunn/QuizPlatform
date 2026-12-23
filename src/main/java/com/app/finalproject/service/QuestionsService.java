package com.app.finalproject.service;

import com.app.finalproject.model.Question;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class QuestionsService {

    private final Map<Integer, Question> questions = new HashMap<>();

    public Question getQuiz(int id) {
        return questions.get(id);
    }


    public List<Question> loadQuizzes() {
        return new ArrayList<>(questions.values());
    }

    public boolean addQuiz(Question question) {
        // returns false if the ID is already taken
        return questions.putIfAbsent(question.getId(), question) == null;
    }

    public boolean editQuiz(Question question) {
        // returns false if there is no question with this ID
        return questions.replace(question.getId(), question) != null;
    }

    public boolean deleteQuiz(int id) {
        return questions.remove(id) != null;
    }
}
