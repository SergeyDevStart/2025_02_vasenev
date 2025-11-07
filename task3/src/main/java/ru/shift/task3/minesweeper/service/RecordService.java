package ru.shift.task3.minesweeper.service;

import ru.shift.task3.minesweeper.dto.AchievementDTO;
import ru.shift.task3.minesweeper.event.GameEvent;
import ru.shift.task3.minesweeper.event.GameEventType;
import ru.shift.task3.minesweeper.event.RecordEvent;
import ru.shift.task3.minesweeper.event.RecordEventType;
import ru.shift.task3.minesweeper.listener.ModelEventListener;
import ru.shift.task3.minesweeper.listener.RecordListener;
import ru.shift.task3.minesweeper.listener.RecordNameInputListener;
import ru.shift.task3.minesweeper.repository.RecordRepository;

import java.util.ArrayList;
import java.util.List;

public class RecordService implements ModelEventListener<GameEvent>, RecordNameInputListener {
    private final RecordRepository repository;
    private final List<RecordListener> listeners = new ArrayList<>();

    public RecordService(RecordRepository repository) {
        this.repository = repository;
    }

    @Override
    public void onModelChanged(GameEvent event) {
        if (event.getEventType() == GameEventType.GAME_WIN) {
            AchievementDTO record = (AchievementDTO) event.getPayLoad();
            var optionalRecord = repository.checkAndUpdate(record);
            if (optionalRecord.isPresent()) {
                for (var listener : List.copyOf(listeners)) {
                    listener.onChangeRecord(new RecordEvent(this, RecordEventType.NEW_RECORD, optionalRecord.get()));
                }
            }
        }
    }

    @Override
    public void onNameInput(AchievementDTO record) {
        var optionalRecord = repository.saveNewRecord(record);
        if (optionalRecord.isPresent()) {
            for (var listener : List.copyOf(listeners)) {
                listener.onChangeRecord(new RecordEvent(this, RecordEventType.RECORDS_UPDATED, optionalRecord.get()));
            }
        }
    }


    public void notifyAllRecords() {
        var snapshotListeners = List.copyOf(listeners);
        var currentRecords = repository.getAll().values();

        for (var record : currentRecords) {
            var event = new RecordEvent(this, RecordEventType.RECORDS_UPDATED, record);
            for (var listener : snapshotListeners) {
                listener.onChangeRecord(event);
            }
        }
    }

    public void addListener(RecordListener listener) {
        listeners.add(listener);
    }

    public void removeListener(RecordListener listener) {
        listeners.remove(listener);
    }
}
