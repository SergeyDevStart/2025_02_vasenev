package ru.shift.task3.minesweeper.event;

import ru.shift.task3.minesweeper.dto.AchievementDTO;

public class HighScoreEvent extends AbstractEvent {
    private final HighScoreEventType eventType;
    private final AchievementDTO record;

    public HighScoreEvent(Object source, HighScoreEventType eventType, AchievementDTO record) {
        super(source);
        this.eventType = eventType;
        this.record = record;
    }

    public HighScoreEventType getEventType() { return eventType; }
    public AchievementDTO getRecord() { return record; }
}
