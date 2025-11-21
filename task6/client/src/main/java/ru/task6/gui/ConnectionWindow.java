package ru.task6.gui;

import ru.task6.controller.ChatUiActions;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ConnectionWindow  {
    private JFrame frame;
    private JTextField usernameField;
    private JTextField hostField;
    private JTextField portField;
    private JButton connectButton;

    private ChatUiActions actions;

    public void setActions(ChatUiActions actions) {
        this.actions = actions;
    }

    public void showWindow() {
        if (frame == null) {
            showConnectionWindow();
        }
        frame.setVisible(true);
    }

    public void hideWindow() {
        if (frame != null) frame.setVisible(false);
    }

    public void showConnectionWindow() {
        frame = new JFrame("Connection window");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        JPanel mainPanel = createMainPanel();
        frame.add(mainPanel);

        connectButton.addActionListener(e -> tryConnect());
    }

    public void showError(String error) {
        JOptionPane.showMessageDialog(frame, error, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private JPanel createMainPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));

        inputPanel.add(new JLabel("Username:"));
        usernameField = new JTextField();
        inputPanel.add(usernameField);

        inputPanel.add(new JLabel("Host:"));
        hostField = new JTextField("localhost");
        inputPanel.add(hostField);

        inputPanel.add(new JLabel("Port:"));
        portField = new JTextField();
        inputPanel.add(portField);

        connectButton = new JButton("Connect");

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(connectButton);

        mainPanel.add(inputPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        return mainPanel;
    }

    private void tryConnect() {
        String username = usernameField.getText().trim();
        String host = hostField.getText().trim();
        String portText = portField.getText().trim();

        if (username.isEmpty()) {
            showError("Enter username");
            return;
        }

        if (host.isEmpty()) {
            showError("Enter host");
            return;
        }

        int port;
        try {
            port = Integer.parseInt(portText);
        } catch (Exception e) {
            showError("Invalid port");
            return;
        }

        actions.connect(username, host, port);
    }
}
