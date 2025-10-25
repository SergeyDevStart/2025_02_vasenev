package ru.shift.task3.minesweeper.view;

public enum GameType {
    NOVICE(9, 9, 2),
    MEDIUM(16, 16, 2),
    EXPERT(16, 30, 2);

    private final int rows;
    private final int columns;
    private final int mines;

    GameType(int rows, int columns, int mines) {
        this.rows = rows;
        this.columns = columns;
        this.mines = mines;
    }

    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
    }

    public int getMines() {
        return mines;
    }
}
