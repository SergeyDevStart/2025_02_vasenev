package ru.shift.task3.minesweeper.model.event;

import ru.shift.task3.minesweeper.model.dto.CellDTO;

import java.util.List;

public class BoardEvent extends AbstractEvent {
    private final BoardEventType eventType;
    private List<CellDTO> changedCells;
    private CellDTO changedCell;

    public BoardEvent(Object source, BoardEventType eventType) {
        super(source);
        this.eventType = eventType;
    }

    public BoardEvent(Object source, BoardEventType eventType, List<CellDTO> changedCells) {
        super(source);
        this.eventType = eventType;
        this.changedCells = changedCells;
    }

    public BoardEvent(Object source, BoardEventType eventType, CellDTO changedCell) {
        super(source);
        this.eventType = eventType;
        this.changedCell = changedCell;
    }

    public BoardEventType getEventType() {
        return eventType;
    }

    public List<CellDTO> getChangedCells() {
        return changedCells;
    }

    public CellDTO getChangedCell() {
        return changedCell;
    }
}
