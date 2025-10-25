package ru.shift.task3.minesweeper.model;

import ru.shift.task3.minesweeper.model.event.AbstractEvent;

public interface ModelEventListener <T extends AbstractEvent> {
    void onModelChanged(T event);
}
