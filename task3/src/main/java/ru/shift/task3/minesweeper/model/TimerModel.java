package ru.shift.task3.minesweeper.model;


import ru.shift.task3.minesweeper.model.event.TimerEvent;
import ru.shift.task3.minesweeper.model.event.TimerEventType;

import javax.swing.*;


public class TimerModel extends AbstractModel<TimerEvent>{
    private Timer swingTimer;
    private int secondsCount;

    public TimerModel() {
        createTimer();
    }

    private void createTimer() {
        if (swingTimer != null) {
            swingTimer.stop();
        }
        swingTimer = new Timer(1000, e -> {
            secondsCount++;
            notifyAboutEvent(new TimerEvent(TimerModel.this, TimerEventType.TIMER_TICK, secondsCount));
        });
    }

    public void startTimer() {
        if (!isRunning()) {
            swingTimer.start();
        }
    }

    public void stopTimer() {
        if (isRunning()) {
            swingTimer.stop();
        }
    }

    public void resetTimer() {
        stopTimer();
        secondsCount = 0;
        SwingUtilities.invokeLater(() -> {
            notifyAboutEvent(new TimerEvent(this, TimerEventType.TIMER_TICK, secondsCount));
        });
    }

    public int getSecondsCount() {
        return secondsCount;
    }

    private boolean isRunning() {
        return swingTimer != null && swingTimer.isRunning();
    }
}
