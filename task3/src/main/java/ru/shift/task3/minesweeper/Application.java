package ru.shift.task3.minesweeper;

import ru.shift.task3.minesweeper.repository.RecordRepository;
import ru.shift.task3.minesweeper.repository.RecordsFileDataSource;
import ru.shift.task3.minesweeper.service.RecordService;
import ru.shift.task3.minesweeper.timer.GameTimer;
import ru.shift.task3.minesweeper.timer.SwingTimerImpl;

public class Application {
    public static void main(String[] args) {
        GameTimer timer = new SwingTimerImpl();
        RecordService service = new RecordService(new RecordRepository(new RecordsFileDataSource()));
        AppConfig app = new AppConfig(timer, service);
        app.startApp();
    }
}
