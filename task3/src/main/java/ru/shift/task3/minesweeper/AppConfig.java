package ru.shift.task3.minesweeper;

import ru.shift.task3.minesweeper.controller.GameController;
import ru.shift.task3.minesweeper.controller.HighScoreController;
import ru.shift.task3.minesweeper.model.GameModel;
import ru.shift.task3.minesweeper.model.HighScoreModel;
import ru.shift.task3.minesweeper.repository.HighScoreFileDataSource;
import ru.shift.task3.minesweeper.shared.GameType;
import ru.shift.task3.minesweeper.timer.GameTimer;
import ru.shift.task3.minesweeper.view.*;

public class AppConfig {
    private final HighScoreModel highScoreModel;
    private final GameModel gameModel;

    private final GameController gameController;
    private final HighScoreController highScoreController;

    private final MainWindow mainWindow;
    private final SettingsWindow settingsWindow;
    private final HighScoresWindow highScoresWindow;
    private final HighScoreInputView inputView;
    private final WinWindow winWindow;
    private final LoseWindow loseWindow;

    public AppConfig(GameTimer timer, HighScoreFileDataSource dataSource) {
        this.highScoreModel = new HighScoreModel(dataSource);
        this.gameModel = new GameModel(timer);

        this.gameController = new GameController(gameModel);
        this.highScoreController = new HighScoreController(highScoreModel);

        this.mainWindow = new MainWindow();
        timer.addListener(mainWindow);

        this.settingsWindow = new SettingsWindow(mainWindow);
        this.highScoresWindow = new HighScoresWindow(mainWindow);
        this.inputView = new HighScoreInputView(mainWindow);
        this.winWindow = new WinWindow(mainWindow);
        this.loseWindow = new LoseWindow(mainWindow);

        connectModelsAndViews();
        setupListeners();
    }

    private void connectModelsAndViews() {
        gameModel.addListener(mainWindow);
        gameModel.addListener(winWindow);
        gameModel.addListener(loseWindow);
        gameModel.addListener(highScoreController);

        highScoreModel.addListener(highScoresWindow);
        highScoreModel.addListener(inputView);
    }

    private void setupListeners() {
        setupGameListeners();
        setupMenuActions();
    }

    private void setupGameListeners() {
        inputView.setInputListener(highScoreController);
        mainWindow.setCellListener(gameController);

        winWindow.setNewGameListener(e -> gameModel.startNewGame(gameModel.getGameType()));
        winWindow.setExitListener(e -> mainWindow.dispose());
        loseWindow.setNewGameListener(e -> gameModel.startNewGame(gameModel.getGameType()));
        loseWindow.setExitListener(e -> mainWindow.dispose());
    }

    private void setupMenuActions() {
        mainWindow.setNewGameMenuAction(e -> gameModel.startNewGame(gameModel.getGameType()));
        mainWindow.setSettingsMenuAction(e -> settingsWindow.setVisible(true));
        mainWindow.setHighScoresMenuAction(e -> highScoresWindow.setVisible(true));
        mainWindow.setExitMenuAction(e -> mainWindow.dispose());

        settingsWindow.setGameTypeListener(gameModel::startNewGame);
    }

    public void startApp() {
        highScoreModel.notifyAllRecords();
        gameModel.startNewGame(GameType.NOVICE);
        mainWindow.setVisible(true);
    }
}
