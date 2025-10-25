package ru.shift.task3.minesweeper.model.event;

import ru.shift.task3.minesweeper.model.dto.RecordDTO;

public class HighScoreEvent extends AbstractEvent {
    private final HighScoreEventType eventType;
    private final RecordDTO record;

    public HighScoreEvent(Object source, HighScoreEventType eventType, RecordDTO record) {
        super(source);
        this.eventType = eventType;
        this.record = record;
    }

    public HighScoreEventType getEventType() { return eventType; }
    public RecordDTO getRecord() { return record; }
}
