package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;

public class ViewFeesForm extends JFrame {

    // --- COLORS & FONTS ---
    private final Color bgColor = Color.BLACK;
    private final Color textColor = Color.WHITE;
    private final Color btnColor = new Color(51, 102, 204); // Blue
    private final Color tableBg = new Color(60, 60, 60);    // Dark Grey rows
    private final Color headerBg = new Color(40, 40, 40);   // Darker Header

    // Constructor 1: Admin (View All)
    public ViewFeesForm() {
        initUI(0); // 0 means show all
    }

    // Constructor 2: Parent/Student (View Specific ID)
    public ViewFeesForm(int studentId) {
        initUI(studentId);
    }

    private void initUI(int targetId) {
        setTitle("Fee Records");
        setSize(800, 500); // Increased size
        setLocationRelativeTo(null);

        // Main Container
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(bgColor);

        // --- 1. HEADER TITLE ---
        JLabel titleLabel = new JLabel("Fee Records", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(textColor);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 15, 0));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // --- 2. TABLE SETUP ---
        String[] cols = {"ID", "Name", "Class", "Amount", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        // Load Data
        boolean foundData = false;
        try (BufferedReader br = new BufferedReader(new FileReader("fees.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 5) {
                    int id = Integer.parseInt(parts[0]);

                    // Filter Logic
                    if (targetId == 0 || id == targetId) {
                        model.addRow(parts);
                        foundData = true;
                    }
                }
            }
        } catch (Exception e) {}

        if (!foundData) {
            String msg = (targetId == 0) ? "No fee records found." : "No fee records found for Student ID " + targetId;
            JOptionPane.showMessageDialog(this, msg);
        }

        // Apply Dark Theme to Table
        styleTable(table);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(bgColor);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // --- 3. BOTTOM PANEL (Close Button) ---
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(bgColor);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

        JButton closeBtn = new JButton("Close");
        styleButton(closeBtn, new Color(80, 80, 80)); // Grey

        closeBtn.addActionListener(e -> dispose());
        bottomPanel.add(closeBtn);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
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
        btn.setPreferredSize(new Dimension(100, 35));
    }
}