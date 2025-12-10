package ui;

import javax.swing.*;
import java.awt.*;
import storage.MessageStorage;
import model.Message;

public class SendMessageForm extends JFrame {
    private JTextArea messageArea;
    private JButton sendBtn, cancelBtn;
    private final String sender;

    public SendMessageForm(String sender) {
        this.sender = sender;
        setTitle("Send Complaint / Message");
        setSize(500, 400); // Increased size for better typing area
        setLocationRelativeTo(null);

        // --- DARK THEME STYLING ---
        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);

        Color bgColor = Color.BLACK;
        Color textColor = Color.WHITE;
        Color fieldColor = new Color(60, 60, 60); // Dark Grey
        Color fieldText = Color.WHITE;
        Color btnColor = new Color(51, 102, 204); // Blue

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(bgColor);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 15, 10, 15); // Padding
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 1. Header Title
        JLabel titleLabel = new JLabel("Compose Message");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(textColor);

        gbc.gridx = 0; gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(titleLabel, gbc);

        // 2. Sender Label (From: ...)
        JLabel senderLbl = new JLabel("From: " + sender);
        senderLbl.setFont(labelFont);
        senderLbl.setForeground(new Color(200, 200, 200)); // Light Grey

        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.WEST;
        mainPanel.add(senderLbl, gbc);

        // 3. Message Text Area (Scrollable)
        JLabel msgLbl = new JLabel("Your Message:");
        msgLbl.setFont(labelFont);
        msgLbl.setForeground(textColor);

        gbc.gridy = 2;
        mainPanel.add(msgLbl, gbc);

        messageArea = new JTextArea(8, 30);
        messageArea.setFont(fieldFont);
        messageArea.setBackground(fieldColor);
        messageArea.setForeground(fieldText);
        messageArea.setCaretColor(Color.WHITE);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        messageArea.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        JScrollPane scrollPane = new JScrollPane(messageArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80)));
        scrollPane.getVerticalScrollBar().setBackground(bgColor);

        gbc.gridy = 3;
        gbc.weighty = 1.0; // Allow it to stretch vertically
        gbc.fill = GridBagConstraints.BOTH;
        mainPanel.add(scrollPane, gbc);

        // 4. Buttons Panel
        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        btnPanel.setBackground(bgColor);

        sendBtn = new JButton("Send Message");
        styleButton(sendBtn, btnColor);

        cancelBtn = new JButton("Cancel");
        styleButton(cancelBtn, new Color(80, 80, 80)); // Grey

        btnPanel.add(sendBtn);
        btnPanel.add(cancelBtn);

        gbc.gridy = 4;
        gbc.weighty = 0.0; // Don't stretch buttons
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(15, 15, 20, 15); // Bottom padding
        mainPanel.add(btnPanel, gbc);

        add(mainPanel);

        // --- LOGIC ---
        sendBtn.addActionListener(e -> {
            String content = messageArea.getText().trim();
            if (content.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please write a message first.");
                return;
            }

            MessageStorage.add(new Message(sender, content, "Pending"));
            JOptionPane.showMessageDialog(this, "Message sent successfully.");
            dispose();
        });

        cancelBtn.addActionListener(e -> dispose());

        setVisible(true);
    }

    // Helper to style buttons
    private void styleButton(JButton btn, Color bg) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(120, 40));
    }
}