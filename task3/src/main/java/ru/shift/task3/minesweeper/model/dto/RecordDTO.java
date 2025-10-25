package ru.shift.task3.minesweeper.model.dto;

import ru.shift.task3.minesweeper.view.GameType;

public class RecordDTO {
    private GameType gameType;
    private String playerName;
    private int time;

    public RecordDTO() {
    }

    public RecordDTO(GameType gameType, String playerName, int time) {
        this.gameType = gameType;
        this.playerName = playerName;
        this.time = time;
    }

    public RecordDTO(GameType gameType, int time) {
        this.gameType = gameType;
        this.time = time;
    }

    public GameType getGameType() { return gameType; }
    public String getPlayerName() { return playerName; }
    public int getTime() { return time; }
}
