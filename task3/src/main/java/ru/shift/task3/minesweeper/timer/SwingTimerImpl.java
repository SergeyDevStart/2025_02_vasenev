package ru.shift.task3.minesweeper.timer;

import ru.shift.task3.minesweeper.listener.TimerListener;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class SwingTimerImpl implements GameTimer {
    private final Timer swingTimer;
    private int secondsCount;
    private final List<TimerListener> listeners = new ArrayList<>();

    public SwingTimerImpl() {
        swingTimer = new javax.swing.Timer(1000, e -> tick());
    }

    private void tick() {
        ++secondsCount;
        for (var listener : List.copyOf(listeners)) {
            listener.onTick(secondsCount);
        }
    }

    @Override
    public void start() {
        if (!swingTimer.isRunning()) {
            swingTimer.start();
        }
    }

    @Override
    public void stop() {
        if (swingTimer.isRunning()) {
            swingTimer.stop();
        }
    }

    @Override
    public void reset() {
        this.stop();
        secondsCount = 0;
        for (TimerListener listener : List.copyOf(listeners)) {
            listener.onTick(secondsCount);
        }
    }

    @Override
    public int getSeconds() {
        return secondsCount;
    }

    @Override
    public void addListener(TimerListener listener) {
        listeners.add(listener);
    }

    @Override
    public void removeListener(TimerListener listener) {
        listeners.remove(listener);
    }
}
