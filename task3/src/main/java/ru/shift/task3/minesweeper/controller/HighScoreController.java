package ru.shift.task3.minesweeper.controller;

import ru.shift.task3.minesweeper.dto.AchievementDTO;
import ru.shift.task3.minesweeper.event.GameEvent;
import ru.shift.task3.minesweeper.event.GameEventType;
import ru.shift.task3.minesweeper.model.HighScoreModel;
import ru.shift.task3.minesweeper.model.ModelEventListener;
import ru.shift.task3.minesweeper.view.HighScoreInputListener;

public class HighScoreController implements ModelEventListener<GameEvent>, HighScoreInputListener {
    private final HighScoreModel highScoreModel;

    public HighScoreController(HighScoreModel model) {
        this.highScoreModel = model;
    }

    @Override
    public void onModelChanged(GameEvent event) {
        if (event.getEventType() == GameEventType.GAME_WIN) {
            AchievementDTO record = (AchievementDTO) event.getPayLoad();
            highScoreModel.checkAndUpdate(record);
        }
    }

    @Override
    public void onNameInput(AchievementDTO record) {
        highScoreModel.saveNewRecord(record);
    }
}
