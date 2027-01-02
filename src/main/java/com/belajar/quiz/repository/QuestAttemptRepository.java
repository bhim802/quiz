package com.belajar.quiz.repository;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;

import com.belajar.quiz.model.QuestAttempt;

public interface QuestAttemptRepository extends JpaRepository<QuestAttempt, Long> {
    boolean existsByPlayerIdAndQuestIdAndCompletedDate(Long playerId, Long questId, LocalDate completedDate);
}