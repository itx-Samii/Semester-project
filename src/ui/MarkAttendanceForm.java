package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import storage.StudentStorage;
import storage.AttendanceStorage;
import model.Student;
import model.Attendance;
import java.util.List;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.awt.*;

public class MarkAttendanceForm extends JFrame {
    private JTable table;
    private JTextField dateField;

    public MarkAttendanceForm(String targetClass) {
        setTitle("Mark Attendance - " + (targetClass.isEmpty() ? "All Classes" : targetClass));
        setSize(700, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // --- DARK THEME STYLING ---
        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);

        Color bgColor = Color.BLACK;
        Color textColor = Color.WHITE;
        Color fieldColor = new Color(60, 60, 60);
        Color btnColor = new Color(51, 102, 204); // Blue

        // --- TOP PANEL: Date Input ---
        JPanel topPanel = new JPanel();
        topPanel.setBackground(bgColor);
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        JLabel dateLbl = new JLabel("Enter Date (DD-MM-YYYY): ");
        dateLbl.setFont(labelFont);
        dateLbl.setForeground(textColor);

        String today = new SimpleDateFormat("dd-MM-yyyy").format(new Date());
        dateField = new JTextField(today, 12);
        styleField(dateField, fieldFont, fieldColor, textColor);

        topPanel.add(dateLbl);
        topPanel.add(dateField);
        add(topPanel, BorderLayout.NORTH);

        // --- CENTER: Student Table ---
        List<Student> students = StudentStorage.loadAll();
        String[] cols = {"ID", "Name", "Class", "Status (P/A)"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);

        boolean foundAny = false;
        for (Student s : students) {
            String sClass = s.className != null ? s.className.trim() : "";
            if (targetClass.isEmpty() || sClass.equalsIgnoreCase(targetClass.trim())) {
                model.addRow(new Object[]{s.id, s.name, s.className, "P"});
                foundAny = true;
            }
        }

        if (!foundAny && !targetClass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No students found for class: " + targetClass);
        }

        table = new JTable(model);
        styleTable(table, fieldColor, textColor); // Apply Dark Table Style

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(bgColor); // Make empty space black
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80))); // Dark border

        add(scrollPane, BorderLayout.CENTER);

        // --- BOTTOM: Buttons ---
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(bgColor);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        JButton saveBtn = new JButton("Save Attendance");
        styleButton(saveBtn, btnColor);

        JButton closeBtn = new JButton("Close");
        styleButton(closeBtn, new Color(80, 80, 80)); // Grey

        saveBtn.addActionListener(e -> saveAttendance());
        closeBtn.addActionListener(e -> dispose());

        bottomPanel.add(saveBtn);
        bottomPanel.add(closeBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    // --- LOGIC ---
    private void saveAttendance() {
        if (table.getRowCount() == 0) return;
        String dateInput = dateField.getText().trim();

        int count = 0;
        for (int i = 0; i < table.getRowCount(); i++) {
            int id = Integer.parseInt(table.getValueAt(i, 0).toString());
            String status = table.getValueAt(i, 3).toString().trim().toUpperCase();

            if (!status.equals("P") && !status.equals("A")) status = "A";

            AttendanceStorage.add(new Attendance(id, dateInput, status));
            count++;
        }
        JOptionPane.showMessageDialog(this, "Attendance saved for " + count + " students.");
        dispose();
    }

    // --- HELPER STYLING METHODS ---

    private void styleField(JTextField field, Font font, Color bg, Color fg) {
        field.setFont(font);
        field.setBackground(bg);
        field.setForeground(fg);
        field.setCaretColor(Color.WHITE);
        field.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(140, 35));
    }

    private void styleTable(JTable table, Color bg, Color fg) {
        table.setBackground(bg);
        table.setForeground(fg);
        table.setSelectionBackground(new Color(51, 102, 204)); // Blue selection
        table.setSelectionForeground(Color.WHITE);
        table.setGridColor(new Color(100, 100, 100));
        table.setRowHeight(25);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JTableHeader header = table.getTableHeader();
        header.setBackground(new Color(40, 40, 40)); // Darker Header
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80)));
    }
}