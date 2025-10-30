package ru.shift.task3.minesweeper.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ru.shift.task3.minesweeper.dto.AchievementDTO;
import ru.shift.task3.minesweeper.shared.GameType;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.EnumMap;
import java.util.Map;

public class HighScoreFileDataSource {
    private static final Path FILE_PATH = Paths.get("highscores.json");
    private final ObjectMapper mapper = new ObjectMapper();

    public Map<GameType, AchievementDTO> loadFromFile() {
        try {
            if (Files.exists(FILE_PATH)) {
                String json = Files.readString(FILE_PATH);
                Map<String, AchievementDTO> map = mapper.readValue(json, new TypeReference<>() {});
                Map<GameType, AchievementDTO> records = new EnumMap<>(GameType.class);
                map.forEach((key, value) -> records.put(GameType.valueOf(key), value));
                return records;
            } else {
                return createDefaultRecords();
            }
        } catch (IOException e) {
            System.err.println("Не удалось загрузить рекорды: " + e.getMessage());
            return createDefaultRecords();
        }
    }

    private Map<GameType, AchievementDTO> createDefaultRecords() {
        String defaultRecordName = "Player";
        int defaultRecordValue = 999;
        Map<GameType, AchievementDTO> defaultRecords = new EnumMap<>(GameType.class);
        for (GameType gameType : GameType.values()) {
            defaultRecords.put(gameType, new AchievementDTO(gameType, defaultRecordName, defaultRecordValue));
        }
        saveRecords(defaultRecords);
        return defaultRecords;
    }

    public void saveRecords(Map<GameType, AchievementDTO> records) {
        try {
            String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(records);
            Files.writeString(
                    FILE_PATH,
                    json,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING
            );
        } catch (IOException e) {
            System.err.println("Не удалось сохранить рекорды: " + e.getMessage());
        }
    }
}
