package com.belajar.quiz.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.belajar.quiz.model.AnswerResult;
import com.belajar.quiz.model.Question;
import com.belajar.quiz.repository.QuestionRepository;

class QuestionServiceTest {

    private final QuestionRepository repository = mock(QuestionRepository.class);
    private final QuestionService service = new QuestionService(repository);

    private Question soalContoh() {
        return new Question(1L, "Apa itu JavaScript?", "Bahasa pemrograman", "Kopi", "Game", "Browser", "A");
    }

    @Test
    void jawabanBenar() {
        when(repository.findById(1L)).thenReturn(Optional.of(soalContoh()));

        AnswerResult result = service.checkAnswer(1L, "A");

        assertTrue(result.isCorrect());
        assertEquals("A", result.getCorrectOption());
    }

    @Test
    void jawabanSalah() {
        when(repository.findById(1L)).thenReturn(Optional.of(soalContoh()));

        AnswerResult result = service.checkAnswer(1L, "C");

        assertFalse(result.isCorrect());
        assertEquals("A", result.getCorrectOption());
    }

    @Test
    void idTidakDitemukan() {
        when(repository.findById(999L)).thenReturn(Optional.empty());

        ResponseStatusException error = assertThrows(ResponseStatusException.class,
                () -> service.checkAnswer(999L, "A"));

        assertEquals(HttpStatus.NOT_FOUND, error.getStatusCode());
    }

    @Test
    void soalAcakMembatasiJumlah() {
        when(repository.findAll()).thenReturn(List.of(soalContoh(), soalContoh(), soalContoh()));

        assertEquals(2, service.getRandom(2).size());
    }
}