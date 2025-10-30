package ru.shift.task3.minesweeper.view;

import ru.shift.task3.minesweeper.dto.AchievementDTO;
import ru.shift.task3.minesweeper.event.HighScoreEvent;
import ru.shift.task3.minesweeper.event.HighScoreEventType;
import ru.shift.task3.minesweeper.model.ModelEventListener;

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
            AchievementDTO record = event.getRecord();
            SwingUtilities.invokeLater(() -> {
                String name = NameInputDialog.askName(parent);
                if (name != null && listener != null) {
                    listener.onNameInput(new AchievementDTO(
                            record.gameType(),
                            trimName(name),
                            record.time()
                    ));
                }
            });
        }
    }

    private String trimName(String name) {
        return name.length() > 15 ? name.substring(0, 15) : name;
    }
}
