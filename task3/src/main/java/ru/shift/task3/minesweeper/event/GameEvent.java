package ru.shift.task3.minesweeper.event;

public class GameEvent extends AbstractEvent {
    private final GameEventType eventType;
    private Object payLoad;

    public GameEvent(Object source, GameEventType eventType, Object payLoad) {
        super(source);
        this.eventType = eventType;
        this.payLoad = payLoad;
    }

    public GameEventType getEventType() {
        return eventType;
    }

    public Object getPayLoad() {
        return payLoad;
    }
}
