package com.belajar.quiz.model;

public class QuestResponse {
    private final Long id;
    private final String title;
    private final int orderNumber;
    private final long questionCount;
    private final boolean completedToday;

    public QuestResponse(Quest quest, long questionCount, boolean completedToday) {
        this.id = quest.getId();
        this.title = quest.getTitle();
        this.orderNumber = quest.getOrderNumber();
        this.questionCount = questionCount;
        this.completedToday = completedToday;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public int getOrderNumber() { return orderNumber; }
    public long getQuestionCount() { return questionCount; }
    public boolean isCompletedToday() { return completedToday; }
}