package ru.shift.task3.minesweeper.model;

import java.util.Objects;

public class CellModel {
    private boolean containsMine;
    private int countNeighMines;
    private CellState state = CellState.CLOSED;
    private final int row;
    private final int column;

    public CellModel(int row, int column) {
        this.row = row;
        this.column = column;
    }

    public CellState getState() {
        return state;
    }

    public void setState(CellState state) {
        this.state = state;
    }

    public boolean isContainsMine() {
        return containsMine;
    }

    public void setContainsMine(boolean containsMine) {
        this.containsMine = containsMine;
    }

    public int getNeighMines() {
        return countNeighMines;
    }

    public void setNeighMines(int countNeighMines) {
        this.countNeighMines = countNeighMines;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public void open() {
        if (state == CellState.OPEN) {
            return;
        }
        if (state == CellState.CLOSED) {
            state = CellState.OPEN;
        }
    }

    public boolean putUpFlag() {
        if (state == CellState.OPEN) {
            return false;
        }
        if (state == CellState.CLOSED) {
            state = CellState.FLAGGED;
        } else if (state == CellState.FLAGGED) {
            state = CellState.CLOSED;
        }
        return true;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CellModel cellModel = (CellModel) o;
        return row == cellModel.row && column == cellModel.column;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, column);
    }
}
