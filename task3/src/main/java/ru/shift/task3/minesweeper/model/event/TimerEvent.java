package ru.shift.task3.minesweeper.model.event;

public class TimerEvent extends AbstractEvent {
    private final TimerEventType type;
    private final int seconds;

    public TimerEvent(Object source, TimerEventType type, int seconds) {
        super(source);
        this.type = type;
        this.seconds = seconds;
    }

    public TimerEventType getType() { return type; }
    public int getSeconds() { return seconds; }
}
