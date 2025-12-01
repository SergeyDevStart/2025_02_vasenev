package ru.task6.gui;

import ru.task6.controller.ChatUiActions;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ChatUiWindow {
    private JFrame frame;
    private JTextArea messageArea;
    private DefaultListModel<String> userListModel;
    private JTextField inputField;
    private String userName = "User";
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private ChatUiActions actions;

    public void setActions(ChatUiActions actions) {
        this.actions = actions;
    }

    public void setUserName(String name) {
        this.userName = name;
    }

    public String getUserName() {
        return userName;
    }

    public void showWindow(boolean sameUser) {
        if (frame == null || !sameUser) {
            showChatGUI();
        }
        frame.setVisible(true);
        inputField.requestFocus();
    }

    public void hideWindow() {
        if (frame != null) {
            frame.setVisible(false);
        }
    }

    public void showChatGUI() {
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
    }

    public void addMessage(String user, String text, LocalDateTime time) {
        String formatted = String.format("[%s] %s: %s%n",
                time.format(formatter),
                user,
                text);

        messageArea.append(formatted);
        messageArea.setCaretPosition(messageArea.getDocument().getLength());
    }

    public void addSystemMessage(String text, LocalDateTime time) {
        String formatted = String.format("[%s] \uD83C\uDF10: %s%n",
                time.format(formatter),
                text);

        messageArea.append(formatted);
        messageArea.setCaretPosition(messageArea.getDocument().getLength());
    }

    public void updateUserList(List<String> users) {
        userListModel.clear();
        users.forEach(userListModel::addElement);
    }

    public void showError(String text) {
        JOptionPane.showMessageDialog(frame, text, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private JPanel createContainerPanel() {
        JPanel containerPanel = new JPanel(new BorderLayout());
        containerPanel.setBorder(new EmptyBorder(0, 0, 10, 0));

        containerPanel.add(createMainPanel(), BorderLayout.CENTER);
        containerPanel.add(createInputPanel(), BorderLayout.SOUTH);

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
}
