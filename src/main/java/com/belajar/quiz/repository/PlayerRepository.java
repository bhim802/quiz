package com.belajar.quiz.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.belajar.quiz.model.Player;

public interface PlayerRepository extends JpaRepository<Player, Long> {
    Optional<Player> findFirstByOrderByIdAsc();
}