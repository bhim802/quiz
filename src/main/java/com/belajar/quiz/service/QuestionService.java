package com.belajar.quiz.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.belajar.quiz.model.AnswerResult;
import com.belajar.quiz.model.Question;
import com.belajar.quiz.model.QuestionResponse;

@Service
public class QuestionService {
    private final List<Question> questions = new ArrayList<>(Arrays.asList(
            new Question(1L, "Apa bahasa Inggris dari 'kucing'?", "Dog", "Cat", "Bird", "Fish", "B"),
            new Question(2L, "Apa bahasa Inggris dari 'makan'?", "Eat", "Drink", "Sleep", "Run", "A"),
            new Question(3L, "Apa bahasa Inggris dari 'buku'?", "Pen", "Bag", "Book", "Desk", "C"),
            new Question(4L, "Apa bahasa Inggris dari 'air'?", "Fire", "Wind", "Soil", "Water", "D"),
            new Question(5L, "Apa bahasa Inggris dari 'rumah'?", "House", "School", "Market", "Office", "A"),
            new Question(6L, "Apa bahasa Inggris dari 'tidur'?", "Walk", "Sleep", "Read", "Sing", "B"),
            new Question(7L, "Apa bahasa Inggris dari 'merah'?", "Blue", "Green", "Red", "Black", "C"),
            new Question(8L, "Apa bahasa Inggris dari 'sekolah'?", "Hospital", "Library", "Station", "School", "D"),
            new Question(9L, "Apa bahasa Inggris dari 'matahari'?", "Sun", "Moon", "Star", "Sky", "A"),
            new Question(10L, "Apa bahasa Inggris dari 'berlari'?", "Jump", "Run", "Swim", "Fly", "B")));

    public List<QuestionResponse> getAll() {
        return questions.stream().map(QuestionResponse::new).toList();
    }

    public List<QuestionResponse> getRandom(int count) {
        List<Question> shuffled = new ArrayList<>(questions);
        Collections.shuffle(shuffled);
        return shuffled.stream()
                .limit(Math.max(0, count))
                .map(QuestionResponse::new)
                .toList();
    }

    public QuestionResponse getById(Long id) {
        return new QuestionResponse(findById(id));
    }

    private Question findById(Long id) {
        return questions.stream()
                .filter(q -> q.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Soal tidak ditemukan"));
    }

    public AnswerResult checkAnswer(Long id, String selectedOption) {
        Question q = findById(id);
        boolean correct = q.getCorrectOption().equalsIgnoreCase(selectedOption);
        return new AnswerResult(correct, q.getCorrectOption());
    }
}