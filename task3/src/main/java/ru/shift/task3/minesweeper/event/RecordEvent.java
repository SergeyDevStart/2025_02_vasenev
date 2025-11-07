package ru.shift.task3.minesweeper.event;

import ru.shift.task3.minesweeper.dto.AchievementDTO;

public class RecordEvent extends AbstractEvent {
    private final RecordEventType eventType;
    private final AchievementDTO record;

    public RecordEvent(Object source, RecordEventType eventType, AchievementDTO record) {
        super(source);
        this.eventType = eventType;
        this.record = record;
    }

    public RecordEventType getEventType() { return eventType; }
    public AchievementDTO getRecord() { return record; }
}
