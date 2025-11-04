package ru.shift.task3.minesweeper.listener;

import ru.shift.task3.minesweeper.event.RecordEvent;

public interface RecordListener {
    void onChangeRecord(RecordEvent event);
}
