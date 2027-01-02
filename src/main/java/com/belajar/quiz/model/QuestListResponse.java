package com.belajar.quiz.model;

import java.util.List;

public class QuestListResponse {
    private final List<QuestResponse> quests;
    private final boolean allCompleted;
    private final String message;

    public QuestListResponse(List<QuestResponse> quests, boolean allCompleted, String message) {
        this.quests = quests;
        this.allCompleted = allCompleted;
        this.message = message;
    }

    public List<QuestResponse> getQuests() { return quests; }
    public boolean isAllCompleted() { return allCompleted; }
    public String getMessage() { return message; }
}