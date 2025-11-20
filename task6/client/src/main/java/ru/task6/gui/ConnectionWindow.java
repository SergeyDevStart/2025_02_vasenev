package ru.task6.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ConnectionWindow implements ChatClientEvents {
    private JFrame frame;
    private JTextField usernameField;
    private JTextField hostField;
    private JTextField portField;
    private JButton connectButton;

    private ChatUiActions actions;

    public void setActions(ChatUiActions actions) {
        this.actions = actions;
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
        frame.setVisible(true);
        usernameField.requestFocus();

        connectButton.setEnabled(true);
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
        connectButton.setEnabled(false);

        String username = usernameField.getText().trim();
        String host = hostField.getText().trim();
        String portText = portField.getText().trim();

        if (username.isEmpty()) {
            showError("Please enter username");
            return;
        }

        if (host.isEmpty()) {
            showError("Please enter host");
            return;
        }

        int port;
        try {
            port = Integer.parseInt(portText);
            if (port < 1 || port > 65535) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            showError("Invalid port number. Please enter a number between 1 and 65535");
            return;
        }

        actions.connect(username, host, port);
    }

    private void showError(String errorText) {
        JOptionPane.showMessageDialog(frame, errorText, "Error", JOptionPane.ERROR_MESSAGE);
        connectButton.setEnabled(true);
    }

    public void close() {
        SwingUtilities.invokeLater(frame::dispose);
    }

    @Override
    public void onConnected() {
        SwingUtilities.invokeLater(frame::dispose);
    }

    @Override
    public void onServerError(String error) {
        SwingUtilities.invokeLater(() -> showError(error));
    }

    @Override
    public void onConnectionError(String error) {
        SwingUtilities.invokeLater(() -> showError(error));
    }
}
