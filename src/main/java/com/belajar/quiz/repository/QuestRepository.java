package com.belajar.quiz.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.belajar.quiz.model.Quest;

public interface QuestRepository extends JpaRepository<Quest, Long> {
}