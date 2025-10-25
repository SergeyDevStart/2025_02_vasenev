package ru.shift.task3.minesweeper.model;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ru.shift.task3.minesweeper.model.dto.RecordDTO;
import ru.shift.task3.minesweeper.model.event.HighScoreEvent;
import ru.shift.task3.minesweeper.model.event.HighScoreEventType;
import ru.shift.task3.minesweeper.view.GameType;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.EnumMap;
import java.util.Map;

public class HighScoreModel extends AbstractModel<HighScoreEvent> {
    private static final Path FILE_PATH = Paths.get("highscores.json");
    private final Map<GameType, RecordDTO> records = new EnumMap<>(GameType.class);
    private final ObjectMapper mapper = new ObjectMapper();

    public HighScoreModel() {
        loadFromFile();
    }

    public void checkAndUpdate(RecordDTO record) {
        RecordDTO current = records.get(record.getGameType());
        if (current == null || record.getTime() < current.getTime()) {
            notifyAboutEvent(new HighScoreEvent(this, HighScoreEventType.NEW_RECORD, record));
        }
    }

    public void saveNewRecord(RecordDTO record) {
        records.put(record.getGameType(), record);
        saveToFile();
        notifyAboutEvent(new HighScoreEvent(this, HighScoreEventType.RECORDS_UPDATED, record));
    }

    public RecordDTO getRecord(GameType type) {
        return records.get(type);
    }

    private void loadFromFile() {
        try {
            if (Files.exists(FILE_PATH)) {
                String json = Files.readString(FILE_PATH);
                Map<String, RecordDTO> map = mapper.readValue(json, new TypeReference<>() {});
                map.forEach((key, value) -> records.put(GameType.valueOf(key), value));
            } else {
                initDefaultRecords();
                saveToFile();
            }
            records.values().forEach(record ->
                    notifyAboutEvent(new HighScoreEvent(this, HighScoreEventType.RECORDS_UPDATED, record))
            );
        } catch (IOException e) {
            System.err.println("Не удалось загрузить рекорды: " + e.getMessage());
        }
    }

    public void notifyAllRecords() {
        records.values().forEach(record ->
                notifyAboutEvent(new HighScoreEvent(this, HighScoreEventType.RECORDS_UPDATED, record))
        );
    }

    private void saveToFile() {
        try {
            String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(records);
            Files.writeString(FILE_PATH, json, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            System.err.println("Не удалось сохранить рекорды: " + e.getMessage());
        }
    }

    private void initDefaultRecords() {
        for (GameType type : GameType.values()) {
            records.put(type, new RecordDTO(type, "Unknown", Integer.MAX_VALUE));
        }
    }
}
