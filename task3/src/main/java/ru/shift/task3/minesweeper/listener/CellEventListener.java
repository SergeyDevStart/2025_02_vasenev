package ru.shift.task3.minesweeper.listener;


import ru.shift.task3.minesweeper.shared.ButtonType;

public interface CellEventListener {
    void onMouseClick(int x, int y, ButtonType buttonType);
}
