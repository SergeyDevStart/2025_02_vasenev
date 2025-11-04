package ru.shift.task3.minesweeper.controller;

import ru.shift.task3.minesweeper.listener.CellEventListener;
import ru.shift.task3.minesweeper.model.GameModel;
import ru.shift.task3.minesweeper.shared.ButtonType;


public class GameController implements CellEventListener {
    private final GameModel model;

    public GameController(GameModel model) {
        this.model = model;
    }

    @Override
    public void onMouseClick(int x, int y, ButtonType buttonType) {
        switch (buttonType) {
            case LEFT_BUTTON -> model.onLeftClick(x, y);
            case RIGHT_BUTTON -> model.onRightClick(x, y);
            case MIDDLE_BUTTON -> model.onMiddleClick(x, y);
        }
    }
}
