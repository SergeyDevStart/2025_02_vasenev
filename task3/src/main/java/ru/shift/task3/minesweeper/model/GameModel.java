package ru.shift.task3.minesweeper.model;

import ru.shift.task3.minesweeper.dto.AchievementDTO;
import ru.shift.task3.minesweeper.event.BoardEvent;
import ru.shift.task3.minesweeper.event.GameEvent;
import ru.shift.task3.minesweeper.event.GameEventType;
import ru.shift.task3.minesweeper.listener.ModelEventListener;
import ru.shift.task3.minesweeper.shared.GameType;
import ru.shift.task3.minesweeper.timer.GameTimer;

public class GameModel extends AbstractModel<GameEvent> {
    private BoardModel board;
    private final GameTimer timer;
    private boolean gameOver;
    private boolean firstClickDone;
    private GameType gameType;

    private final ModelEventListener<BoardEvent> boardListener = this::onBoardEvent;

    public GameModel(GameTimer timer) {
        this.timer = timer;
    }

    public void startNewGame(GameType gameType) {
        if (this.board != null) {
            this.board.removeListener(boardListener);
        }

        this.gameType = gameType;
        this.board = new BoardModel(gameType.getRows(), gameType.getColumns(), gameType.getMines());
        this.board.addListener(boardListener);

        notifyAboutEvent(new GameEvent(this, GameEventType.NEW_GAME, gameType));

        this.timer.reset();

        this.firstClickDone = false;
        this.gameOver = false;
    }

    public void onLeftClick(int posR, int posC) {
        if (gameOver) {
            return;
        }
        if (!firstClickDone) {
            board.placeMines(posR, posC);
            board.calculateCountAdjacentMines();
            timer.start();
            firstClickDone = true;
        }
        board.openCell(posR, posC);
    }

    public void onRightClick(int posR, int posC) {
        if (!gameOver) {
            board.toggleFlag(posR, posC);
            notifyAboutEvent(new GameEvent(this, GameEventType.CHANGE_MINES_COUNT, board.getRemainingMinesCount()));
        }
    }

    public void onMiddleClick(int posR, int posC) {
        if (!gameOver) {
            board.middleOpen(posR, posC);
        }
    }

    private void onBoardEvent(BoardEvent event) {
        switch (event.getEventType()) {
            case GAME_LOSS -> {
                gameOver = true;
                timer.stop();
                board.revealAllMines();
                notifyAboutEvent(new GameEvent(this, GameEventType.GAME_LOSE, getGameType()));
            }
            case TOGGLED_FLAG -> notifyAboutEvent(
                    new GameEvent(this, GameEventType.TOGGLED_FLAG, event.getChangedCell())
            );
            case CELLS_CHANGED -> notifyAboutEvent(
                    new GameEvent(this, GameEventType.BOARD_UPDATED, event.getChangedCells())
            );
            case GAME_WIN -> {
                gameOver = true;
                timer.stop();
                AchievementDTO record = new AchievementDTO(getGameType(), timer.getSeconds());
                notifyAboutEvent(new GameEvent(this, GameEventType.GAME_WIN, record));
            }
        }
    }

    public GameType getGameType() {
        return gameType;
    }

}
