package ru.shift.task3.minesweeper.model;

import ru.shift.task3.minesweeper.dto.AchievementDTO;
import ru.shift.task3.minesweeper.event.HighScoreEvent;
import ru.shift.task3.minesweeper.event.HighScoreEventType;
import ru.shift.task3.minesweeper.repository.HighScoreFileDataSource;
import ru.shift.task3.minesweeper.shared.GameType;

import java.util.EnumMap;
import java.util.Map;

public class HighScoreModel extends AbstractModel<HighScoreEvent> {
    private final HighScoreFileDataSource dataSource;
    private final Map<GameType, AchievementDTO> records = new EnumMap<>(GameType.class);

    public HighScoreModel(HighScoreFileDataSource dataSource) {
        this.dataSource = dataSource;
        records.putAll(dataSource.loadFromFile());
    }

    public void checkAndUpdate(AchievementDTO record) {
        AchievementDTO current = records.get(record.gameType());
        if (current == null || record.time() < current.time()) {
            records.put(record.gameType(), record);
            dataSource.saveRecords(records);
            notifyAboutEvent(new HighScoreEvent(this, HighScoreEventType.NEW_RECORD, record));
        }
    }

    public AchievementDTO getRecord(GameType type) {
        return records.get(type);
    }

    public void saveNewRecord(AchievementDTO record) {
        records.put(record.gameType(), record);
        dataSource.saveRecords(records);
        notifyAboutEvent(new HighScoreEvent(this, HighScoreEventType.RECORDS_UPDATED, record));
    }

    public void notifyAllRecords() {
        records.values().forEach(record ->
                notifyAboutEvent(new HighScoreEvent(this, HighScoreEventType.RECORDS_UPDATED, record))
        );
    }
}
