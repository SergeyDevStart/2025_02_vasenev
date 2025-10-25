package ru.shift.task3.minesweeper.model.dto;

import ru.shift.task3.minesweeper.model.CellState;

public class CellDTO {
    private final int row;
    private final int col;
    private final boolean hasMine;
    private final int neighMines;
    private final CellState state;

    public CellDTO(int row, int col, boolean hasMine, int neighMines, CellState state) {
        this.row = row;
        this.col = col;
        this.hasMine = hasMine;
        this.neighMines = neighMines;
        this.state = state;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public boolean isHasMine() {
        return hasMine;
    }

    public int getNeighMines() {
        return neighMines;
    }

    public CellState getState() {
        return state;
    }
}
