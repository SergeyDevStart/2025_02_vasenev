package ru.shift.task3.minesweeper.timer;

import ru.shift.task3.minesweeper.listener.TimerListener;

public interface GameTimer {
    void start();
    void stop();
    void reset();
    int getSeconds();
    void addListener(TimerListener listener);
    void removeListener(TimerListener listener);
}
