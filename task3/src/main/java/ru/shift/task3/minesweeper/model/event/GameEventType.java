package ru.shift.task3.minesweeper.model.event;

public enum GameEventType {
    GAME_WIN,
    GAME_LOSE,
    NEW_GAME,
    CHANGE_MINES_COUNT,
    BOARD_UPDATED,
    TIMER_TICK,
    TOGGLED_FLAG
}
