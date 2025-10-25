package ru.shift.task3.minesweeper.dto;

import ru.shift.task3.minesweeper.GameType;


public record AchievementDTO(GameType gameType, String playerName, int time) {
    public AchievementDTO(GameType gameType, int time) {
        this(gameType, "Player", time);
    }
}
