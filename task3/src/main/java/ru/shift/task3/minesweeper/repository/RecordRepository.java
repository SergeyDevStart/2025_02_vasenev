package ru.shift.task3.minesweeper.repository;

import ru.shift.task3.minesweeper.dto.AchievementDTO;
import ru.shift.task3.minesweeper.shared.GameType;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;

public class RecordRepository {
    private final RecordsFileDataSource dataSource;
    private final Map<GameType, AchievementDTO> records = new EnumMap<>(GameType.class);

    public RecordRepository(RecordsFileDataSource dataSource) {
        this.dataSource = dataSource;
        this.records.putAll(dataSource.loadFromFile());
    }

    public Optional<AchievementDTO> checkAndUpdate(AchievementDTO record) {
        AchievementDTO current = records.get(record.gameType());
        if (current == null || record.time() < current.time()) {
            records.put(record.gameType(), record);
            dataSource.saveRecords(records);
            return Optional.of(record);
        }
        return Optional.empty();
    }

    public Optional<AchievementDTO> saveNewRecord(AchievementDTO record) {
        records.put(record.gameType(), record);
        dataSource.saveRecords(records);
        return Optional.of(record);
    }

    public Map<GameType, AchievementDTO> getAll() {
        return Collections.unmodifiableMap(records);
    }
}
