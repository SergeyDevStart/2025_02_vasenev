package ru.shift.task3.minesweeper.view;


import ru.shift.task3.minesweeper.controller.GameController;
import ru.shift.task3.minesweeper.controller.HighScoreController;
import ru.shift.task3.minesweeper.model.GameModel;
import ru.shift.task3.minesweeper.model.HighScoreModel;
import ru.shift.task3.minesweeper.model.TimerModel;

public class Application {
    public static void main(String[] args) {
        TimerModel timerModel = new TimerModel();
        HighScoreModel highScoreModel = new HighScoreModel();
        GameModel gameModel = new GameModel(timerModel);


        GameController controller = new GameController(gameModel);
        HighScoreController highScoreController = new HighScoreController(highScoreModel);

        MainWindow mainWindow = new MainWindow();
        SettingsWindow settingsView = new SettingsWindow(mainWindow);
        HighScoresWindow highScoresView = new HighScoresWindow(mainWindow);
        HighScoreInputView inputView = new HighScoreInputView(mainWindow);
        WinWindow winWindow = new WinWindow(mainWindow);
        LoseWindow loseWindow = new LoseWindow(mainWindow);

        gameModel.addListener(mainWindow);
        gameModel.addListener(winWindow);
        gameModel.addListener(loseWindow);
        gameModel.addListener(highScoreController);

        highScoreModel.addListener(highScoresView);
        highScoreModel.addListener(inputView);

        inputView.setInputListener(highScoreController);
        mainWindow.setCellListener(controller);

        winWindow.setNewGameListener(e -> gameModel.startNewGame(gameModel.getGameType()));
        winWindow.setExitListener(e -> mainWindow.dispose());
        loseWindow.setNewGameListener(e -> gameModel.startNewGame(gameModel.getGameType()));
        loseWindow.setExitListener(e -> mainWindow.dispose());

        mainWindow.setNewGameMenuAction(e -> gameModel.startNewGame(gameModel.getGameType()));
        mainWindow.setSettingsMenuAction(e -> settingsView.setVisible(true));
        mainWindow.setHighScoresMenuAction(e -> highScoresView.setVisible(true));
        mainWindow.setExitMenuAction(e -> mainWindow.dispose());

        settingsView.setGameTypeListener(gameModel::startNewGame);

        highScoreModel.notifyAllRecords();
        gameModel.startNewGame(GameType.NOVICE);
        mainWindow.setVisible(true);
    }
}
