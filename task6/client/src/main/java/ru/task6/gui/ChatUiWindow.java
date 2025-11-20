package ru.task6.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ChatUiWindow implements ChatClientEvents {
    private JFrame frame;
    private JTextArea messageArea;
    private DefaultListModel<String> userListModel;
    private JTextField inputField;

    private ChatUiActions actions;

    public void setActions(ChatUiActions actions) {
        this.actions = actions;
    }

    public void showChatGUI(String userName) {
        frame = new JFrame("Chat - " + userName);
        frame.setSize(600, 500);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                actions.disconnect();
            }
        });

        JPanel containerPanel = createContainerPanel();
        frame.add(containerPanel);
        frame.setVisible(true);
        inputField.requestFocus();
    }

    private JPanel createContainerPanel() {
        JPanel containerPanel = new JPanel(new BorderLayout());
        containerPanel.setBorder(new EmptyBorder(0, 0, 10, 0));

        JPanel finalPanel = new JPanel(new BorderLayout());

        JPanel mainPanel = createMainPanel();
        JPanel inputPanel = createInputPanel();

        finalPanel.add(mainPanel, BorderLayout.CENTER);
        finalPanel.add(inputPanel, BorderLayout.SOUTH);

        containerPanel.add(finalPanel, BorderLayout.CENTER);

        return containerPanel;
    }

    private JPanel createMainPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));

        messageArea = new JTextArea();
        messageArea.setEditable(false);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        messageArea.setText("");

        JScrollPane messageScroll = new JScrollPane(messageArea);

        userListModel = new DefaultListModel<>();
        JList<String> clientList = new JList<>(userListModel);
        JScrollPane listScroll = new JScrollPane(clientList);
        listScroll.setPreferredSize(new Dimension(150, 0));
        listScroll.setBorder(BorderFactory.createTitledBorder("Clients"));

        contentPanel.add(messageScroll, BorderLayout.CENTER);
        contentPanel.add(listScroll, BorderLayout.EAST);

        JSeparator separator = new JSeparator();

        mainPanel.add(contentPanel, BorderLayout.CENTER);
        mainPanel.add(separator, BorderLayout.SOUTH);

        return mainPanel;
    }

    private JPanel createInputPanel() {
        JPanel inputPanel = new JPanel(new BorderLayout(10, 10));
        inputPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        inputField = new JTextField();

        JButton sendButton = new JButton("Send");
        JButton disconnectButton = new JButton("Disconnect");

        sendButton.addActionListener(e -> sendMessage());
        disconnectButton.addActionListener(e -> confirmDisconnect());
        inputField.addActionListener(e -> sendMessage());

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        buttonPanel.add(sendButton);
        buttonPanel.add(disconnectButton);

        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(buttonPanel, BorderLayout.EAST);

        return inputPanel;
    }

    private void confirmDisconnect() {
        int result = JOptionPane.showConfirmDialog(
                frame,
                "Disconnect from server?",
                "Confirm Disconnect",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
        if (result == JOptionPane.YES_OPTION) {
            actions.disconnect();
        }
    }

    private void sendMessage() {
        String text = inputField.getText().trim();
        if (!text.isEmpty()) {
            actions.sendMessage(text);
            inputField.setText("");
        }
    }

    public void close() {
        SwingUtilities.invokeLater(() -> {
            if (frame != null) {
                frame.dispose();
            }
        });
    }

    @Override
    public void onChatMessage(String userName, String textMessage, LocalDateTime timestamp) {
        String formatted = String.format("[%s] %s: %s%n",
                timestamp.format(DateTimeFormatter.ofPattern("HH:mm:ss")),
                userName,
                textMessage);
        SwingUtilities.invokeLater(() -> {
            messageArea.append(formatted);
            messageArea.setCaretPosition(messageArea.getDocument().getLength());
        });
    }

    @Override
    public void onUserList(List<String> users) {
        SwingUtilities.invokeLater(() -> {
            userListModel.clear();
            users.forEach(userListModel::addElement);
        });
    }
    @Override
    public void onServerError(String errorText) {
        SwingUtilities.invokeLater(() ->
                JOptionPane.showMessageDialog(frame, errorText, "Server Error", JOptionPane.ERROR_MESSAGE));
    }


    @Override
    public void onDisconnected() {
        SwingUtilities.invokeLater(frame::dispose);
    }
}
