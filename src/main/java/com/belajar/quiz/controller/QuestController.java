package com.belajar.quiz.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.belajar.quiz.model.QuestListResponse;
import com.belajar.quiz.model.QuestionResponse;
import com.belajar.quiz.service.QuestService;

@RestController
@RequestMapping("/api/quests")
public class QuestController {

    private final QuestService questService;

    public QuestController(QuestService questService) {
        this.questService = questService;
    }

    @GetMapping
    public QuestListResponse getQuests() {
        return questService.getQuests();
    }

    @GetMapping("/{id}/questions")
    public List<QuestionResponse> getQuestions(@PathVariable Long id) {
        return questService.getQuestions(id);
    }
}