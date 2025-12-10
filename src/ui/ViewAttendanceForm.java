package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import storage.AttendanceStorage;
import storage.StudentStorage;
import model.Attendance;
import model.Student;
import java.util.List;
import java.awt.*;

public class ViewAttendanceForm extends JFrame {

    // --- COLORS & FONTS ---
    private final Color bgColor = Color.BLACK;
    private final Color textColor = Color.WHITE;
    private final Color btnColor = new Color(51, 102, 204); // Blue
    private final Color tableBg = new Color(60, 60, 60);    // Dark Grey for rows
    private final Color headerBg = new Color(40, 40, 40);   // Darker for header

    // Constructor 1: For Admin/Teacher (Filter by Class Name)
    public ViewAttendanceForm(String filterClass) {
        initUI(0, filterClass); // 0 means "Ignore ID"
    }

    // Constructor 2: For Student/Parent (Filter by Student ID)
    public ViewAttendanceForm(int studentId) {
        initUI(studentId, ""); // "" means "Ignore Class"
    }

    private void initUI(int filterId, String filterClass) {
        setTitle("Attendance Records");
        setSize(800, 500); // Increased size for table visibility
        setLocationRelativeTo(null);

        // Main Panel with BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(bgColor);

        // --- 1. HEADER TITLE ---
        JLabel titleLabel = new JLabel("Attendance Records", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(textColor);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 15, 0));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // --- 2. TABLE SETUP ---
        String[] cols = {"ID", "Name", "Class", "Date", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        // Load Data Logic (Same as before)
        List<Attendance> attendanceList = AttendanceStorage.loadAll();
        List<Student> allStudents = StudentStorage.loadAll();

        boolean foundData = false;
        for (Attendance a : attendanceList) {
            Student student = allStudents.stream()
                    .filter(s -> s.id == a.studentID)
                    .findFirst().orElse(null);

            String sName = (student != null) ? student.name : "Unknown";
            String sClass = (student != null) ? student.className : "";

            boolean match = true;

            // 1. Check ID Filter (For Parents/Students)
            if (filterId > 0 && a.studentID != filterId) {
                match = false;
            }

            // 2. Check Class Filter (For Teachers)
            if (filterClass != null && !filterClass.isEmpty() && !sClass.trim().equalsIgnoreCase(filterClass.trim())) {
                match = false;
            }

            if (match) {
                model.addRow(new Object[]{a.studentID, sName, sClass, a.date, a.status});
                foundData = true;
            }
        }

        if (!foundData) {
            JOptionPane.showMessageDialog(this, "No attendance records found.");
        }

        // Apply Dark Theme to Table
        styleTable(table);

        // Scroll Pane Styling
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(bgColor); // Make empty area black
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20)); // Side padding
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // --- 3. BOTTOM PANEL (Close Button) ---
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(bgColor);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

        JButton closeBtn = new JButton("Close");
        styleButton(closeBtn, new Color(80, 80, 80)); // Grey Button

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
        table.setSelectionBackground(btnColor); // Blue selection
        table.setSelectionForeground(Color.WHITE);
        table.setGridColor(new Color(100, 100, 100));
        table.setRowHeight(28); // Taller rows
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