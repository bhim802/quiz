package com.belajar.quiz.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.belajar.quiz.model.Player;
import com.belajar.quiz.model.Quest;
import com.belajar.quiz.model.QuestListResponse;
import com.belajar.quiz.repository.QuestAttemptRepository;
import com.belajar.quiz.repository.QuestRepository;
import com.belajar.quiz.repository.QuestionRepository;

class QuestServiceTest {

    private final QuestRepository questRepository = mock(QuestRepository.class);
    private final QuestionRepository questionRepository = mock(QuestionRepository.class);
    private final QuestAttemptRepository attemptRepository = mock(QuestAttemptRepository.class);
    private final PlayerService playerService = mock(PlayerService.class);
    private final Clock clock = Clock.fixed(Instant.parse("2027-01-02T03:00:00Z"), ZoneId.of("Asia/Jakarta"));

    private final QuestService service = new QuestService(
            questRepository, questionRepository, attemptRepository, playerService, clock);

    private void siapkanTigaQuest() {
        when(playerService.getCurrentPlayer()).thenReturn(new Player("Tes"));
        when(questRepository.findAllByOrderByOrderNumberAsc()).thenReturn(List.of(
                new Quest("Function", 1), new Quest("Sejarah JavaScript", 2), new Quest("Perulangan", 3)));
        when(questionRepository.countByQuestId(any())).thenReturn(5L);
    }

    @Test
    void belumAdaQuestSelesai() {
        siapkanTigaQuest();
        when(attemptRepository.existsByPlayerIdAndQuestIdAndCompletedDate(any(), any(), any())).thenReturn(false);

        QuestListResponse result = service.getQuests();

        assertEquals(3, result.getQuests().size());
        assertFalse(result.isAllCompleted());
        assertNull(result.getMessage());
    }

    @Test
    void semuaQuestSelesaiMunculPesanReset() {
        siapkanTigaQuest();
        when(attemptRepository.existsByPlayerIdAndQuestIdAndCompletedDate(any(), any(), any())).thenReturn(true);

        QuestListResponse result = service.getQuests();

        assertTrue(result.isAllCompleted());
        assertEquals("Semua quest hari ini selesai. Quest reset besok.", result.getMessage());
    }

    @Test
    void questTidakDitemukan() {
        when(questRepository.existsById(99L)).thenReturn(false);

        ResponseStatusException error = assertThrows(ResponseStatusException.class,
                () -> service.getQuestions(99L));

        assertEquals(HttpStatus.NOT_FOUND, error.getStatusCode());
    }
}