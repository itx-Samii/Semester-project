package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import storage.MessageStorage;
import model.Message;
import java.util.List;
import java.awt.*;

public class ViewMessagesForm extends JFrame {

    private final Color bgColor = Color.BLACK;
    private final Color textColor = Color.WHITE;
    private final Color btnColor = new Color(51, 102, 204);
    private final Color tableBg = new Color(60, 60, 60);
    private final Color headerBg = new Color(40, 40, 40);

    // Constructor for Parent (View only their own messages)
    public ViewMessagesForm(boolean isAdmin, String filterSender) {
        setTitle(isAdmin ? "Admin Inbox (Reply Mode)" : "My Messages");
        setSize(800, 500);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(bgColor);

        // Header
        JLabel titleLabel = new JLabel(isAdmin ? "All Complaints" : "My Messages & Replies", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(textColor);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 15, 0));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // Table Data
        List<Message> list = MessageStorage.loadAll();

        // Admin sees "Sender", Parent just sees "Message" & "Reply"
        String[] cols = isAdmin ? new String[]{"ID", "Sender", "Message", "Reply / Status"}
                : new String[]{"My Message", "Admin Reply"};

        DefaultTableModel model = new DefaultTableModel(cols, 0);

        int index = 0; // Track actual index in the list
        for (Message m : list) {
            // FILTER: If not admin, only show messages from this specific parent
            if (!isAdmin && filterSender != null && !m.sender.equals(filterSender)) {
                index++;
                continue;
            }

            if (isAdmin) {
                // Admin sees ID (to help logic), Sender, Content, Reply
                model.addRow(new Object[]{index, m.sender, m.content, m.reply});
            } else {
                // Parent sees Content and Reply
                model.addRow(new Object[]{m.content, m.reply});
            }
            index++;
        }

        JTable table = new JTable(model);
        styleTable(table);

        // Hide ID column for Admin visual cleanliness (optional, but keeping it helps debugging)
        if(isAdmin) table.getColumnModel().getColumn(0).setMaxWidth(40);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(bgColor);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(bgColor);

        if (isAdmin) {
            JButton replyBtn = new JButton("Reply to Selected");
            styleButton(replyBtn, btnColor);

            replyBtn.addActionListener(e -> {
                int row = table.getSelectedRow();
                if (row == -1) {
                    JOptionPane.showMessageDialog(this, "Select a message to reply to.");
                    return;
                }

                // Get the real list index from the hidden ID column
                int realIndex = Integer.parseInt(table.getValueAt(row, 0).toString());
                String currentReply = (String) table.getValueAt(row, 3);

                String reply = JOptionPane.showInputDialog(this, "Enter Reply:", currentReply);
                if (reply != null && !reply.trim().isEmpty()) {
                    // Update list and save
                    list.get(realIndex).reply = reply;
                    MessageStorage.saveAll(list);
                    JOptionPane.showMessageDialog(this, "Reply Sent!");
                    dispose();
                    new ViewMessagesForm(true); // Refresh
                }
            });
            bottomPanel.add(replyBtn);
        }

        JButton closeBtn = new JButton("Close");
        styleButton(closeBtn, new Color(80, 80, 80));
        closeBtn.addActionListener(e -> dispose());
        bottomPanel.add(closeBtn);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        add(mainPanel);
        setVisible(true);
    }

    // Constructor shortcut for Admin
    public ViewMessagesForm(boolean isAdmin) {
        this(isAdmin, null);
    }

    // Styling Helpers
    private void styleTable(JTable table) {
        table.setBackground(tableBg);
        table.setForeground(textColor);
        table.setSelectionBackground(btnColor);
        table.setSelectionForeground(Color.WHITE);
        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setBackground(headerBg);
        table.getTableHeader().setForeground(textColor);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(150, 40));
    }
}