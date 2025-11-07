package ru.shift.task3.minesweeper.view;

import ru.shift.task3.minesweeper.dto.AchievementDTO;
import ru.shift.task3.minesweeper.event.RecordEvent;
import ru.shift.task3.minesweeper.event.RecordEventType;
import ru.shift.task3.minesweeper.listener.RecordListener;
import ru.shift.task3.minesweeper.listener.RecordNameInputListener;

import javax.swing.*;

public class RecordNameInputWindow implements RecordListener {
    private final JFrame parent;
    private RecordNameInputListener listener;

    public RecordNameInputWindow(JFrame parent) {
        this.parent = parent;
    }

    public void setInputListener(RecordNameInputListener listener) {
        this.listener = listener;
    }

    @Override
    public void onChangeRecord(RecordEvent event) {
        if (event.getEventType() == RecordEventType.NEW_RECORD) {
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
