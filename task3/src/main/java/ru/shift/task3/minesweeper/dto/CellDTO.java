package ru.shift.task3.minesweeper.dto;

import ru.shift.task3.minesweeper.model.CellState;

public record CellDTO(int row, int col, boolean hasMine, int neighMines, CellState state) {}
