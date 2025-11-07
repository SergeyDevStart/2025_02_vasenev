package ru.shift.task3.minesweeper.model;

import ru.shift.task3.minesweeper.event.AbstractEvent;
import ru.shift.task3.minesweeper.listener.ModelEventListener;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractModel<T extends AbstractEvent> {
    private final List<ModelEventListener<T>> listeners = new ArrayList<>();

    public void addListener(ModelEventListener<T> listener) {
        listeners.add(listener);
    }

    public void removeListener(ModelEventListener<T> listener) {
        listeners.remove(listener);
    }

    public void notifyAboutEvent(T event) {
        for (ModelEventListener<T> listener : List.copyOf(listeners)) {
            listener.onModelChanged(event);
        }
    }
}
