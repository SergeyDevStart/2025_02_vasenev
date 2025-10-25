package ru.shift.task3.minesweeper.model.event;

public abstract class AbstractEvent {
    private final Object source;

    public AbstractEvent(Object source) {
        this.source = source;
    }

    public Object getSource() {
        return source;
    }
}
