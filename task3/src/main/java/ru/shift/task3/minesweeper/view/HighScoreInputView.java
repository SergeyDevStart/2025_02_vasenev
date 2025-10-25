package ru.shift.task3.minesweeper.view;

import ru.shift.task3.minesweeper.model.ModelEventListener;
import ru.shift.task3.minesweeper.model.dto.RecordDTO;
import ru.shift.task3.minesweeper.model.event.HighScoreEvent;
import ru.shift.task3.minesweeper.model.event.HighScoreEventType;

import javax.swing.*;

public class HighScoreInputView implements ModelEventListener<HighScoreEvent> {
    private final JFrame parent;
    private HighScoreInputListener listener;

    public HighScoreInputView(JFrame parent) {
        this.parent = parent;
    }

    public void setInputListener(HighScoreInputListener listener) {
        this.listener = listener;
    }

    @Override
    public void onModelChanged(HighScoreEvent event) {
        if (event.getEventType() == HighScoreEventType.NEW_RECORD) {
            RecordDTO record = event.getRecord();
            SwingUtilities.invokeLater(() -> {
                String name = NameInputDialog.askName(parent);
                if (name != null && listener != null) {
                    listener.onNameInput(new RecordDTO(
                            record.getGameType(),
                            name,
                            record.getTime()
                    ));
                }
            });
        }
    }
}
