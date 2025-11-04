package ru.shift.task3.minesweeper.listener;


import ru.shift.task3.minesweeper.shared.GameType;

public interface GameTypeListener {
    void onGameTypeChanged(GameType gameType);
}
