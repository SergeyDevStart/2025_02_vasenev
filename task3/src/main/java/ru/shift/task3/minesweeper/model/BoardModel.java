package ru.shift.task3.minesweeper.model;

import ru.shift.task3.minesweeper.model.dto.CellDTO;
import ru.shift.task3.minesweeper.model.event.BoardEvent;
import ru.shift.task3.minesweeper.model.event.BoardEventType;

import java.util.*;

public class BoardModel extends AbstractModel<BoardEvent> {
    private final CellModel[][] board;
    private final int rows;
    private final int columns;
    private final int totalMines;
    private int openedCellsCount;
    private final int nonMinesCellsCount;

    public BoardModel(int rows, int columns, int totalMines) {
        this.rows = rows;
        this.columns = columns;
        this.totalMines = totalMines;
        this.nonMinesCellsCount = rows * columns - totalMines;
        this.board = new CellModel[rows][columns];
        initBoard();
    }

    private void initBoard() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                board[r][c] = new CellModel(r, c);
            }
        }
    }

    private void notifyCellsChanged(List<CellModel> changedCells) {
        List<CellDTO> cellsDTO = new ArrayList<>();
        for (CellModel changedCell : changedCells) {
            cellsDTO.add(new CellDTO(
                    changedCell.getRow(),
                    changedCell.getColumn(),
                    changedCell.isContainsMine(),
                    changedCell.getNeighMines(),
                    changedCell.getState()
            ));
        }

        notifyAboutEvent(new BoardEvent(this, BoardEventType.CELLS_CHANGED, cellsDTO));
    }

    private void notifyGameWin() {
        notifyAboutEvent(new BoardEvent(this, BoardEventType.GAME_WIN));
    }

    private void notifyGameLose() {
        notifyAboutEvent(new BoardEvent(this, BoardEventType.GAME_LOSS));
    }

    private void notifyToggledFlag(CellModel changedCell) {
        notifyAboutEvent(new BoardEvent(this, BoardEventType.TOGGLED_FLAG,
                new CellDTO(
                        changedCell.getRow(),
                        changedCell.getColumn(),
                        changedCell.isContainsMine(),
                        changedCell.getNeighMines(),
                        changedCell.getState()
                )));
    }

    private CellModel getCell(int row, int column) {
        return board[row][column];
    }

    public void placeMines(int firstClickR, int firstClickC) {
        List<int[]> positions = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                if (!(r == firstClickR && c == firstClickC)) {
                    positions.add(new int[]{r, c});
                }
            }
        }
        Collections.shuffle(positions, new Random());
        for (int i = 0; i < totalMines; i++) {
            int[] position = positions.get(i);
            board[position[0]][position[1]].setContainsMine(true);
        }
    }

    private List<CellModel> calculateAndGetAdjacentCells(int posR, int posC) {
        List<CellModel> neighCells = new ArrayList<>();
        for (int deltaR = -1; deltaR <= 1; deltaR++) {
            for (int deltaC = -1; deltaC <= 1; deltaC++) {
                if (deltaR == 0 && deltaC == 0) {
                    continue;
                }
                int neighR = deltaR + posR;
                int neighC = deltaC + posC;
                if (isInBounds(neighR, neighC)) {
                    neighCells.add(getCell(neighR, neighC));
                }
            }
        }
        return neighCells;
    }

    public void calculateCountAdjacentMines() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                if (!getCell(r, c).isContainsMine()) {
                    int count = countNeighMines(r, c);
                    getCell(r, c).setNeighMines(count);
                }
            }
        }
    }

    private int countNeighMines(int posR, int posC) {
        int count = 0;
        for (int deltaR = -1; deltaR <= 1; deltaR++) {
            for (int deltaC = -1; deltaC <= 1; deltaC++) {
                if (deltaR == 0 && deltaC == 0) {
                    continue;
                }
                int neighR = deltaR + posR;
                int neighC = deltaC + posC;
                if (isInBounds(neighR, neighC) && getCell(neighR, neighC).isContainsMine()) {
                    count++;
                }
            }
        }
        return count;
    }

    private boolean isInBounds(int posR, int posC) {
        return posR >= 0 && posR < rows && posC >= 0 && posC < columns;
    }

    public int getRemainingMinesCount() {
        int flaggedCellCount = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                if (getCell(r, c).getState() == CellState.FLAGGED) {
                    flaggedCellCount++;
                }
            }
        }
        return totalMines - flaggedCellCount;
    }

    public void openCell(int posR, int posC) {
        CellModel cell = getCell(posR, posC);

        if (cell.getState() == CellState.OPEN || cell.getState() == CellState.FLAGGED) {
            return;
        }

        if (cell.isContainsMine()) {
            cell.open();
            notifyGameLose();
            return;
        }

        List<CellModel> changedCells = openCellsRecursively(posR, posC);
        notifyCellsChanged(changedCells);

        if (checkWin()) {
            notifyGameWin();
        }
    }

    public void toggleFlag(int posR, int posC) {
        CellModel cell = getCell(posR, posC);
        if (cell.getState() == CellState.OPEN) {
            return;
        }
        int flaggedCell = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                if (getCell(r, c).getState() == CellState.FLAGGED) {
                    flaggedCell++;
                }
            }
        }
        if (cell.getState() == CellState.CLOSED && flaggedCell >= totalMines) {
            return;
        }

        if (cell.putUpFlag()) {
            notifyToggledFlag(cell);
        }
    }

    public void middleOpen(int posR, int posC) {
        CellModel cell = getCell(posR, posC);
        if (!checkMiddleClick(cell)) {
            return;
        }

        List<CellModel> changedCells = new ArrayList<>();

        for (CellModel neighCell : calculateAndGetAdjacentCells(posR, posC)) {
            if (neighCell.getState() != CellState.CLOSED) {
                continue;
            }

            if (neighCell.isContainsMine()) {
                neighCell.open();
                changedCells.add(neighCell);
                notifyGameLose();
                notifyCellsChanged(changedCells);
                return;
            }

            changedCells.addAll(openCellsRecursively(neighCell.getRow(), neighCell.getColumn()));
        }

        if (!changedCells.isEmpty()) {
            notifyCellsChanged(changedCells);
            if (checkWin()) {
                notifyGameWin();
            }
        }
    }

    private boolean checkMiddleClick(CellModel cell) {
        return cell != null
                && cell.getState() == CellState.OPEN
                && cell.getNeighMines() > 0
                && countFlaggedNeighbors(cell.getRow(), cell.getColumn()) == cell.getNeighMines();
    }

    private int countFlaggedNeighbors(int row, int col) {
        int count = 0;
        for (CellModel neighbor : calculateAndGetAdjacentCells(row, col)) {
            if (neighbor.getState() == CellState.FLAGGED) {
                count++;
            }
        }
        return count;
    }


    private List<CellModel> openCellsRecursively(int posR, int posC) {
        List<CellModel> changedCells = new ArrayList<>();
        Queue<CellModel> queueCells = new LinkedList<>();
        Set<CellModel> visitedCells = new HashSet<>();

        CellModel firstCell = getCell(posR, posC);
        queueCells.add(firstCell);
        visitedCells.add(firstCell);

        while (!queueCells.isEmpty()) {
            CellModel currentCell = queueCells.poll();

            if ((currentCell.getState() != CellState.CLOSED) || currentCell.isContainsMine()) {
                continue;
            }

            currentCell.open();
            changedCells.add(currentCell);
            openedCellsCount++;

            if (currentCell.getNeighMines() == 0) {
                for (CellModel neighCell : calculateAndGetAdjacentCells(currentCell.getRow(), currentCell.getColumn())) {
                    if (!visitedCells.contains(neighCell) && !neighCell.isContainsMine()) {
                        visitedCells.add(neighCell);
                        queueCells.add(neighCell);
                    }
                }
            }
        }
        return changedCells;
    }

    public void revealAllMines() {
        List<CellModel> mines = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                CellModel cell = board[r][c];
                if (cell.isContainsMine()) {
                    cell.open();
                    mines.add(cell);
                }
            }
        }
        notifyCellsChanged(mines);
    }

    private boolean checkWin() {
        return openedCellsCount == nonMinesCellsCount;
    }
}
