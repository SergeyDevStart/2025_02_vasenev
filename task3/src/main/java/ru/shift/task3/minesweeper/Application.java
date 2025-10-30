package ru.shift.task3.minesweeper;

import ru.shift.task3.minesweeper.repository.HighScoreFileDataSource;
import ru.shift.task3.minesweeper.timer.GameTimer;
import ru.shift.task3.minesweeper.timer.SwingTimerImpl;

public class Application {
    public static void main(String[] args) {
        GameTimer timer = new SwingTimerImpl();
        HighScoreFileDataSource dataSource = new HighScoreFileDataSource();
        AppConfig app = new AppConfig(timer, dataSource);
        app.startApp();
    }
}
