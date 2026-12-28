package com.belajar.quiz.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.belajar.quiz.model.AnswerResult;
import com.belajar.quiz.model.Question;
import com.belajar.quiz.model.QuestionResponse;
import com.belajar.quiz.repository.QuestionRepository;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;

    public QuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public List<QuestionResponse> getAll() {
        return questionRepository.findAll().stream().map(QuestionResponse::new).toList();
    }

    public QuestionResponse getById(Long id) {
        return new QuestionResponse(findById(id));
    }

    public List<QuestionResponse> getRandom(int count) {
        List<Question> shuffled = new ArrayList<>(questionRepository.findAll());
        Collections.shuffle(shuffled);
        return shuffled.stream()
                .limit(Math.max(0, count))
                .map(QuestionResponse::new)
                .toList();
    }

    private Question findById(Long id) {
        return questionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Soal tidak ditemukan"));
    }

    public AnswerResult checkAnswer(Long id, String selectedOption) {
        Question q = findById(id);
        boolean correct = q.getCorrectOption().equalsIgnoreCase(selectedOption);
        return new AnswerResult(correct, q.getCorrectOption());
    }
}