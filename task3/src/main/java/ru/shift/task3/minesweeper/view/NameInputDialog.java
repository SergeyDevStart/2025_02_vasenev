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
        setSize(320, 180);
        setLocationRelativeTo(parent);

        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        add(contentPanel, BorderLayout.CENTER);

        JLabel label = new JLabel("Введите ваше имя:");
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setFont(new Font("SansSerif", Font.PLAIN, 14));
        contentPanel.add(label, BorderLayout.NORTH);

        nameField = new JTextField(15);
        nameField.setHorizontalAlignment(JTextField.CENTER);
        nameField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        JPanel inputPanel = new JPanel();
        inputPanel.add(nameField);
        contentPanel.add(inputPanel, BorderLayout.CENTER);

        okButton = new JButton("OK");
        okButton.setPreferredSize(new Dimension(80, 30));
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(okButton);
        contentPanel.add(buttonPanel, BorderLayout.SOUTH);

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
