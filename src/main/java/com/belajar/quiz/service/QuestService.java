package com.belajar.quiz.service;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.belajar.quiz.model.Player;
import com.belajar.quiz.model.QuestListResponse;
import com.belajar.quiz.model.QuestResponse;
import com.belajar.quiz.model.QuestionResponse;
import com.belajar.quiz.repository.QuestAttemptRepository;
import com.belajar.quiz.repository.QuestRepository;
import com.belajar.quiz.repository.QuestionRepository;

@Service
public class QuestService {

    private final QuestRepository questRepository;
    private final QuestionRepository questionRepository;
    private final QuestAttemptRepository attemptRepository;
    private final PlayerService playerService;
    private final Clock clock;

    public QuestService(QuestRepository questRepository, QuestionRepository questionRepository,
            QuestAttemptRepository attemptRepository, PlayerService playerService, Clock clock) {
        this.questRepository = questRepository;
        this.questionRepository = questionRepository;
        this.attemptRepository = attemptRepository;
        this.playerService = playerService;
        this.clock = clock;
    }

    public QuestListResponse getQuests() {
        Player player = playerService.getCurrentPlayer();
        LocalDate today = LocalDate.now(clock);

        List<QuestResponse> quests = questRepository.findAllByOrderByOrderNumberAsc().stream()
                .map(q -> new QuestResponse(
                        q,
                        questionRepository.countByQuestId(q.getId()),
                        attemptRepository.existsByPlayerIdAndQuestIdAndCompletedDate(
                                player.getId(), q.getId(), today)))
                .toList();

        boolean allCompleted = !quests.isEmpty() && quests.stream().allMatch(QuestResponse::isCompletedToday);
        String message = allCompleted ? "Semua quest hari ini selesai. Quest reset besok." : null;
        return new QuestListResponse(quests, allCompleted, message);
    }

    public List<QuestionResponse> getQuestions(Long questId) {
        if (!questRepository.existsById(questId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Quest tidak ditemukan");
        }
        return questionRepository.findByQuestId(questId).stream()
                .map(QuestionResponse::new)
                .toList();
    }
}