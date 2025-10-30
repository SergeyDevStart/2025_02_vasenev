package ru.shift.task3.minesweeper.view;


import ru.shift.task3.minesweeper.shared.GameType;

public interface GameTypeListener {
    void onGameTypeChanged(GameType gameType);
}
