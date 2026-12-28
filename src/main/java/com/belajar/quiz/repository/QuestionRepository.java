package com.belajar.quiz.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.belajar.quiz.model.Question;

public interface QuestionRepository extends JpaRepository<Question, Long> {
}