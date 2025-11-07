package ru.shift.task3.minesweeper;

import ru.shift.task3.minesweeper.controller.GameController;
import ru.shift.task3.minesweeper.model.GameModel;
import ru.shift.task3.minesweeper.service.RecordService;
import ru.shift.task3.minesweeper.shared.GameType;
import ru.shift.task3.minesweeper.timer.GameTimer;
import ru.shift.task3.minesweeper.view.*;

public class AppConfig {
    private final RecordService recordService;
    private final GameModel gameModel;

    private final GameController gameController;

    private final MainWindow mainWindow;
    private final SettingsWindow settingsWindow;
    private final RecordsWindow recordsWindow;
    private final RecordNameInputWindow inputWindow;
    private final WinWindow winWindow;
    private final LoseWindow loseWindow;

    public AppConfig(GameTimer timer, RecordService recordService) {
        this.recordService = recordService;
        this.gameModel = new GameModel(timer);

        this.gameController = new GameController(gameModel);

        this.mainWindow = new MainWindow();
        timer.addListener(mainWindow);

        this.settingsWindow = new SettingsWindow(mainWindow);
        this.recordsWindow = new RecordsWindow(mainWindow);
        this.inputWindow = new RecordNameInputWindow(mainWindow);
        this.winWindow = new WinWindow(mainWindow);
        this.loseWindow = new LoseWindow(mainWindow);

        connectModelsAndViews();
        setupListeners();
    }

    private void connectModelsAndViews() {
        gameModel.addListener(mainWindow);
        gameModel.addListener(winWindow);
        gameModel.addListener(loseWindow);
        gameModel.addListener(recordService);

        recordService.addListener(recordsWindow);
        recordService.addListener(inputWindow);
    }

    private void setupListeners() {
        setupGameListeners();
        setupMenuActions();
    }

    private void setupGameListeners() {
        inputWindow.setInputListener(recordService);
        mainWindow.setCellListener(gameController);

        winWindow.setNewGameListener(e -> gameModel.startNewGame(gameModel.getGameType()));
        winWindow.setExitListener(e -> mainWindow.dispose());
        loseWindow.setNewGameListener(e -> gameModel.startNewGame(gameModel.getGameType()));
        loseWindow.setExitListener(e -> mainWindow.dispose());
    }

    private void setupMenuActions() {
        mainWindow.setNewGameMenuAction(e -> gameModel.startNewGame(gameModel.getGameType()));
        mainWindow.setSettingsMenuAction(e -> settingsWindow.setVisible(true));
        mainWindow.setHighScoresMenuAction(e -> recordsWindow.setVisible(true));
        mainWindow.setExitMenuAction(e -> mainWindow.dispose());

        settingsWindow.setGameTypeListener(gameModel::startNewGame);
    }

    public void startApp() {
        recordService.notifyAllRecords();
        gameModel.startNewGame(GameType.NOVICE);
        mainWindow.setVisible(true);
    }
}
