package ui;

import javax.swing.*;
import model.Teacher;
import java.awt.*;

public class TeacherDashboard extends JFrame {

    // --- COLORS & FONTS ---
    private final Color bgColor = Color.BLACK;
    private final Color btnColor = new Color(51, 102, 204); // Blue
    private final Color logoutColor = new Color(204, 0, 0); // Red
    private final Color textColor = Color.WHITE;
    private final Font btnFont = new Font("Segoe UI", Font.BOLD, 14);

    public TeacherDashboard(Teacher teacher) {
        setTitle("Teacher Dashboard - " + teacher.name);
        setSize(600, 400); // Increased size
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main Container
        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(bgColor);

        // --- 1. HEADER TITLE ---
        JLabel titleLabel = new JLabel("Teacher Portal: " + teacher.name, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(textColor);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 5, 0));
        mainContainer.add(titleLabel, BorderLayout.NORTH);

        // Sub-header for Class
        JLabel classLabel = new JLabel("Class In-Charge: " + teacher.assignedClass, SwingConstants.CENTER);
        classLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        classLabel.setForeground(new Color(200, 200, 200)); // Light Grey

        // Combine headers
        JPanel headerPanel = new JPanel(new GridLayout(2,1));
        headerPanel.setBackground(bgColor);
        headerPanel.add(titleLabel);
        headerPanel.add(classLabel);
        mainContainer.add(headerPanel, BorderLayout.NORTH);

        // --- 2. GRID PANEL (Buttons) ---
        // 3 Rows, 2 Columns layout
        JPanel gridPanel = new JPanel(new GridLayout(3, 2, 15, 15));
        gridPanel.setBackground(bgColor);
        gridPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 30, 40));

        // Create Buttons
        JButton viewStudentsBtn = createButton("View My Students", btnColor);
        JButton markAttendanceBtn = createButton("Mark Attendance", btnColor);
        JButton viewAttendanceBtn = createButton("View Class Attendance", btnColor);
        JButton addResultBtn = createButton("Add Result", btnColor);
        JButton logoutBtn = createButton("Logout", logoutColor);

        // --- ACTIONS ---
        viewStudentsBtn.addActionListener(e -> new ViewStudentsForm(teacher.assignedClass));
        markAttendanceBtn.addActionListener(e -> new MarkAttendanceForm(teacher.assignedClass));
        viewAttendanceBtn.addActionListener(e -> new ViewAttendanceForm(teacher.assignedClass));
        addResultBtn.addActionListener(e -> new AddResultForm());

        logoutBtn.addActionListener(e -> {
            new LoginForm();
            dispose();
        });

        // --- ADD TO GRID ---
        gridPanel.add(viewStudentsBtn);
        gridPanel.add(markAttendanceBtn);
        gridPanel.add(viewAttendanceBtn);
        gridPanel.add(addResultBtn);
        gridPanel.add(logoutBtn);
        gridPanel.add(new JLabel("")); // Spacer to fill grid

        mainContainer.add(gridPanel, BorderLayout.CENTER);
        add(mainContainer);

        setVisible(true);
    }

    // --- HELPER TO STYLE BUTTONS ---
    private JButton createButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(btnFont);
        btn.setBackground(bg);
        btn.setForeground(textColor);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}