package ru.shift.task3.minesweeper;


import ru.shift.task3.minesweeper.controller.GameController;
import ru.shift.task3.minesweeper.controller.HighScoreController;
import ru.shift.task3.minesweeper.model.GameModel;
import ru.shift.task3.minesweeper.model.HighScoreModel;
import ru.shift.task3.minesweeper.model.TimerModel;
import ru.shift.task3.minesweeper.view.*;

public class Application {
    public static void main(String[] args) {
        TimerModel timerModel = new TimerModel();
        HighScoreModel highScoreModel = new HighScoreModel();
        GameModel gameModel = new GameModel(timerModel);

        GameController gameController = new GameController(gameModel);
        HighScoreController highScoreController = new HighScoreController(highScoreModel);

        MainWindow mainWindow = new MainWindow();
        SettingsWindow settingsWindow = new SettingsWindow(mainWindow);
        HighScoresWindow highScoresWindow = new HighScoresWindow(mainWindow);
        HighScoreInputView inputView = new HighScoreInputView(mainWindow);
        WinWindow winWindow = new WinWindow(mainWindow);
        LoseWindow loseWindow = new LoseWindow(mainWindow);

        gameModel.addListener(mainWindow);
        gameModel.addListener(winWindow);
        gameModel.addListener(loseWindow);
        gameModel.addListener(highScoreController);

        highScoreModel.addListener(highScoresWindow);
        highScoreModel.addListener(inputView);

        inputView.setInputListener(highScoreController);
        mainWindow.setCellListener(gameController);

        winWindow.setNewGameListener(e -> gameModel.startNewGame(gameModel.getGameType()));
        winWindow.setExitListener(e -> mainWindow.dispose());
        loseWindow.setNewGameListener(e -> gameModel.startNewGame(gameModel.getGameType()));
        loseWindow.setExitListener(e -> mainWindow.dispose());

        mainWindow.setNewGameMenuAction(e -> gameModel.startNewGame(gameModel.getGameType()));
        mainWindow.setSettingsMenuAction(e -> settingsWindow.setVisible(true));
        mainWindow.setHighScoresMenuAction(e -> highScoresWindow.setVisible(true));
        mainWindow.setExitMenuAction(e -> mainWindow.dispose());

        settingsWindow.setGameTypeListener(gameModel::startNewGame);

        highScoreModel.notifyAllRecords();
        gameModel.startNewGame(GameType.NOVICE);
        mainWindow.setVisible(true);
    }
}
