package ru.shift.task3.minesweeper.controller;


import ru.shift.task3.minesweeper.ButtonType;

public interface CellEventListener {
    void onMouseClick(int x, int y, ButtonType buttonType);
}
