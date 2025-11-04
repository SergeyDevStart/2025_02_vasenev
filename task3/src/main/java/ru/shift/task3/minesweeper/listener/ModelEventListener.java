package ru.shift.task3.minesweeper.listener;

import ru.shift.task3.minesweeper.event.AbstractEvent;

public interface ModelEventListener <T extends AbstractEvent> {
    void onModelChanged(T event);
}
