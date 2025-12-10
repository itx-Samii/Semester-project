package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.io.*;

public class ViewComplaintsForm extends JFrame {

    // --- COLORS & FONTS ---
    private final Color bgColor = Color.BLACK;
    private final Color textColor = Color.WHITE;
    private final Color btnColor = new Color(51, 102, 204); // Blue
    private final Color tableBg = new Color(60, 60, 60);    // Dark Grey rows
    private final Color headerBg = new Color(40, 40, 40);   // Darker Header

    public ViewComplaintsForm() {
        setTitle("View Complaints");
        setSize(800, 500); // Increased size
        setLocationRelativeTo(null);

        // Main Container
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(bgColor);

        // --- 1. HEADER TITLE ---
        JLabel titleLabel = new JLabel("Complaints & Messages", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(textColor);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 15, 0));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // --- 2. TABLE SETUP ---
        String[] cols = {"Sender", "Message", "Reply"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        // Load messages
        boolean foundData = false;
        try (BufferedReader br = new BufferedReader(new FileReader("messages.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 3) {
                    model.addRow(parts);
                    foundData = true;
                }
            }
        } catch (Exception e) {}

        if (!foundData) {
            JOptionPane.showMessageDialog(this, "No messages found.");
        }

        // Apply Dark Theme to Table
        styleTable(table);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(bgColor);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // --- 3. BOTTOM PANEL (Buttons) ---
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(bgColor);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

        JButton replyBtn = new JButton("Reply to Selected");
        styleButton(replyBtn, btnColor);

        JButton closeBtn = new JButton("Close");
        styleButton(closeBtn, new Color(80, 80, 80)); // Grey

        // Reply Logic
        replyBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a message row first.");
                return;
            }

            String currentReply = (String) model.getValueAt(row, 2);
            String reply = JOptionPane.showInputDialog(this, "Enter Reply:", currentReply);

            if (reply != null && !reply.trim().isEmpty()) {
                model.setValueAt(reply, row, 2);
                saveMessages(table);
                JOptionPane.showMessageDialog(this, "Reply saved.");
            }
        });

        closeBtn.addActionListener(e -> dispose());

        bottomPanel.add(replyBtn);
        bottomPanel.add(closeBtn);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private void saveMessages(JTable table) {
        try (PrintWriter pw = new PrintWriter(new FileWriter("messages.txt"))) {
            for (int i = 0; i < table.getRowCount(); i++) {
                pw.println(table.getValueAt(i,0) + "|" + table.getValueAt(i,1) + "|" + table.getValueAt(i,2));
            }
        } catch (Exception e) {}
    }

    // --- HELPER STYLING METHODS ---

    private void styleTable(JTable table) {
        table.setBackground(tableBg);
        table.setForeground(textColor);
        table.setSelectionBackground(btnColor);
        table.setSelectionForeground(Color.WHITE);
        table.setGridColor(new Color(100, 100, 100));
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setShowVerticalLines(false);

        // Header Styling
        JTableHeader header = table.getTableHeader();
        header.setBackground(headerBg);
        header.setForeground(textColor);
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80)));
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(160, 35));
    }
}