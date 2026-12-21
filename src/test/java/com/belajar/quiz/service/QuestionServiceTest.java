package com.belajar.quiz.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.belajar.quiz.model.AnswerResult;

class QuestionServiceTest {

    private final QuestionService service = new QuestionService();

    @Test
    void jawabanBenar() {
        AnswerResult result = service.checkAnswer(1L, "B");

        assertTrue(result.isCorrect());
        assertEquals("B", result.getCorrectOption());
    }

    @Test
    void jawabanSalah() {
        AnswerResult result = service.checkAnswer(1L, "A");

        assertFalse(result.isCorrect());
        assertEquals("B", result.getCorrectOption());
    }

    @Test
    void idTidakDitemukan() {
        ResponseStatusException error = assertThrows(ResponseStatusException.class,
                () -> service.checkAnswer(999L, "A"));

        assertEquals(HttpStatus.NOT_FOUND, error.getStatusCode());
    }
}