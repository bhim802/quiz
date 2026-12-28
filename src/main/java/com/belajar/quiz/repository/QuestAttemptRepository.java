package com.belajar.quiz.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.belajar.quiz.model.QuestAttempt;

public interface QuestAttemptRepository extends JpaRepository<QuestAttempt, Long> {
}