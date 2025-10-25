package ru.shift.task3.minesweeper.view;

import javax.swing.*;
import java.awt.*;

public class NameInputDialog extends JDialog {
    private JTextField nameField;
    private JButton okButton;
    private String playerName;

    public NameInputDialog(JFrame parent) {
        super(parent, "Новый рекорд!", true);
        setLayout(new BorderLayout(10, 10));
        setSize(300, 150);
        setLocationRelativeTo(parent);

        JLabel label = new JLabel("Введите ваше имя:");
        nameField = new JTextField();
        okButton = new JButton("OK");

        add(label, BorderLayout.NORTH);
        add(nameField, BorderLayout.CENTER);
        add(okButton, BorderLayout.SOUTH);

        okButton.addActionListener(e -> {
            playerName = nameField.getText().trim();
            if (playerName.isEmpty()) playerName = "Player";
            dispose();
        });
    }

    public String getPlayerName() {
        return playerName;
    }

    public static String askName(JFrame parent) {
        NameInputDialog dialog = new NameInputDialog(parent);
        dialog.setVisible(true);
        return dialog.getPlayerName();
    }
}
