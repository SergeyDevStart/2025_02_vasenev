package ru.shift.task3.minesweeper.view;

import ru.shift.task3.minesweeper.dto.CellDTO;
import ru.shift.task3.minesweeper.event.GameEvent;
import ru.shift.task3.minesweeper.listener.CellEventListener;
import ru.shift.task3.minesweeper.listener.ModelEventListener;
import ru.shift.task3.minesweeper.listener.TimerListener;
import ru.shift.task3.minesweeper.shared.ButtonType;
import ru.shift.task3.minesweeper.shared.GameType;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class MainWindow extends JFrame implements ModelEventListener<GameEvent>, TimerListener {
    private final Container contentPane;
    private final GridBagLayout mainLayout;

    private JMenuItem newGameMenu;
    private JMenuItem highScoresMenu;
    private JMenuItem settingsMenu;
    private JMenuItem exitMenu;

    private CellEventListener listener;

    private JButton[][] cellButtons;
    private JLabel timerLabel;
    private JLabel bombsCounterLabel;

    public MainWindow() {
        super("Miner");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        createMenu();

        contentPane = getContentPane();
        mainLayout = new GridBagLayout();
        contentPane.setLayout(mainLayout);

        contentPane.setBackground(new Color(144, 158, 184));
    }

    private void createMenu() {
        JMenuBar menuBar = new JMenuBar();
        JMenu gameMenu = new JMenu("Menu");

        gameMenu.add(newGameMenu = new JMenuItem("New Game"));
        gameMenu.addSeparator();
        gameMenu.add(highScoresMenu = new JMenuItem("High Scores"));
        gameMenu.add(settingsMenu = new JMenuItem("Settings"));
        gameMenu.addSeparator();
        gameMenu.add(exitMenu = new JMenuItem("Exit"));

        menuBar.add(gameMenu);
        setJMenuBar(menuBar);
    }

    public void setNewGameMenuAction(ActionListener listener) {
        newGameMenu.addActionListener(listener);
    }

    public void setHighScoresMenuAction(ActionListener listener) {
        highScoresMenu.addActionListener(listener);
    }

    public void setSettingsMenuAction(ActionListener listener) {
        settingsMenu.addActionListener(listener);
    }

    public void setExitMenuAction(ActionListener listener) {
        exitMenu.addActionListener(listener);
    }

    public void setCellListener(CellEventListener listener) {
        this.listener = listener;
    }

    public void setCellImage(int rowIdx, int colIdx, GameImage gameImage) {
        cellButtons[rowIdx][colIdx].setIcon(gameImage.getImageIcon());
    }

    public void setBombsCount(int bombsCount) {
        bombsCounterLabel.setText(String.valueOf(bombsCount));
    }

    public void setTimerValue(int value) {
        timerLabel.setText(String.valueOf(value));
    }

    public void createGameField(int rowsCount, int colsCount) {
        contentPane.removeAll();
        setPreferredSize(new Dimension(20 * colsCount + 70, 20 * rowsCount + 110));

        addButtonsPanel(createButtonsPanel(rowsCount, colsCount));
        addTimerImage();
        addTimerLabel(timerLabel = new JLabel("000"));
        addBombCounter(bombsCounterLabel = new JLabel("0"));
        addBombCounterImage();

        pack();
        setLocationRelativeTo(null);
    }

    private JPanel createButtonsPanel(int numberOfRows, int numberOfCols) {
        cellButtons = new JButton[numberOfRows][numberOfCols];
        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setPreferredSize(new Dimension(20 * numberOfCols, 20 * numberOfRows));
        buttonsPanel.setLayout(new GridLayout(numberOfRows, numberOfCols, 0, 0));

        for (int row = 0; row < numberOfRows; row++) {
            for (int col = 0; col < numberOfCols; col++) {
                final int rowIdx = row;
                final int colIdx = col;

                cellButtons[rowIdx][colIdx] = new JButton(GameImage.CLOSED.getImageIcon());
                cellButtons[rowIdx][colIdx].addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseReleased(MouseEvent e) {
                        if (listener == null) {
                            return;
                        }

                        switch (e.getButton()) {
                            case MouseEvent.BUTTON1:
                                listener.onMouseClick(rowIdx, colIdx, ButtonType.LEFT_BUTTON);
                                break;
                            case MouseEvent.BUTTON2:
                                listener.onMouseClick(rowIdx, colIdx, ButtonType.MIDDLE_BUTTON);
                                break;
                            case MouseEvent.BUTTON3:
                                listener.onMouseClick(rowIdx, colIdx, ButtonType.RIGHT_BUTTON);
                                break;
                            default:
                                // Other mouse buttons are ignored
                        }
                    }
                });
                buttonsPanel.add(cellButtons[rowIdx][colIdx]);
            }
        }

        return buttonsPanel;
    }

    private void addButtonsPanel(JPanel buttonsPanel) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;
        gbc.gridheight = 1;
        gbc.insets = new Insets(20, 20, 5, 20);
        mainLayout.setConstraints(buttonsPanel, gbc);
        contentPane.add(buttonsPanel);
    }

    private void addTimerImage() {
        JLabel label = new JLabel(GameImage.TIMER.getImageIcon());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.EAST;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.insets = new Insets(0, 20, 0, 0);
        gbc.weightx = 0.1;
        mainLayout.setConstraints(label, gbc);
        contentPane.add(label);
    }

    private void addTimerLabel(JLabel timerLabel) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 5, 0, 0);
        mainLayout.setConstraints(timerLabel, gbc);
        contentPane.add(timerLabel);
    }

    private void addBombCounter(JLabel bombsCounterLabel) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.EAST;
        gbc.gridx = 2;
        gbc.insets = new Insets(0, 0, 0, 0);
        gbc.weightx = 0.7;
        mainLayout.setConstraints(bombsCounterLabel, gbc);
        contentPane.add(bombsCounterLabel);
    }

    private void addBombCounterImage() {
        JLabel label = new JLabel(GameImage.BOMB_ICON.getImageIcon());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 3;
        gbc.insets = new Insets(0, 5, 0, 20);
        gbc.weightx = 0.1;
        mainLayout.setConstraints(label, gbc);
        contentPane.add(label);
    }

    @Override
    public void onModelChanged(GameEvent event) {
        handleGameEvent(event);
    }

    @Override
    public void onTick(int seconds) {
        setTimerValue(seconds);
    }

    private void handleGameEvent(GameEvent event) {
        switch (event.getEventType()) {
            case NEW_GAME -> {
                GameType type = (GameType) event.getPayLoad();
                createGameField(type.getRows(), type.getColumns());
                setBombsCount(type.getMines());
                setTimerValue(0);
            }

            case BOARD_UPDATED -> updateCells(event.getPayLoad());
            case TOGGLED_FLAG -> updateSingleCell((CellDTO) event.getPayLoad());
            case CHANGE_MINES_COUNT -> setBombsCount((int) event.getPayLoad());
        }
    }

    private void updateCells(Object payload) {
        if (payload instanceof List<?> list) {
            for (Object o : list) {
                if (o instanceof CellDTO cell) updateCellImage(cell);
            }
        }
    }

    private void updateSingleCell(CellDTO cell) {
        updateCellImage(cell);
    }

    private void updateCellImage(CellDTO cell) {
        GameImage image = switch (cell.state()) {
            case CLOSED -> GameImage.CLOSED;
            case FLAGGED -> GameImage.MARKED;
            case OPEN -> cell.hasMine()
                    ? GameImage.BOMB
                    : switch (cell.neighMines()) {
                case 0 -> GameImage.EMPTY;
                case 1 -> GameImage.NUM_1;
                case 2 -> GameImage.NUM_2;
                case 3 -> GameImage.NUM_3;
                case 4 -> GameImage.NUM_4;
                case 5 -> GameImage.NUM_5;
                case 6 -> GameImage.NUM_6;
                case 7 -> GameImage.NUM_7;
                case 8 -> GameImage.NUM_8;
                default -> GameImage.EMPTY;
            };
        };
        setCellImage(cell.row(), cell.col(), image);
    }
}
