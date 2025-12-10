package ui;

import javax.swing.*;
import java.awt.*;
import model.Student;

public class StudentDashboard extends JFrame {

    // --- COLORS & FONTS ---
    private final Color bgColor = Color.BLACK;
    private final Color btnColor = new Color(51, 102, 204); // Blue
    private final Color logoutColor = new Color(204, 0, 0); // Red
    private final Color textColor = Color.WHITE;
    private final Font btnFont = new Font("Segoe UI", Font.BOLD, 14);

    public StudentDashboard(Student student) {
        setTitle("Student Portal - " + student.name);
        setSize(600, 400); // Increased size for better layout
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main Container
        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(bgColor);

        // --- 1. HEADER TITLE ---
        JLabel titleLabel = new JLabel("Welcome, " + student.name, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(textColor);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        mainContainer.add(titleLabel, BorderLayout.NORTH);

        // --- 2. GRID PANEL (Buttons) ---
        // 3 Rows, 2 Columns layout for 5 buttons
        JPanel gridPanel = new JPanel(new GridLayout(3, 2, 15, 15));
        gridPanel.setBackground(bgColor);
        gridPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 30, 40));

        // Create Buttons
        JButton btnProfile = createButton("View Profile", btnColor);
        JButton btnAttendance = createButton("View Attendance", btnColor);
        JButton btnResult = createButton("View Result", btnColor);
        JButton btnFees = createButton("View Fees", btnColor);
        JButton btnLogout = createButton("Logout", logoutColor);

        // --- ACTIONS ---
        btnProfile.addActionListener(e -> {
            String msg = "ID: " + student.id + "\nName: " + student.name + "\nClass: " + student.className;
            JOptionPane.showMessageDialog(this, msg, "My Profile", JOptionPane.INFORMATION_MESSAGE);
        });

        btnAttendance.addActionListener(e -> new ViewAttendanceForm(student.id));

        // Ensure ViewResultsForm exists in your project, or this line will error
        btnResult.addActionListener(e -> new ViewResultsForm(student.id));

        btnFees.addActionListener(e -> new ViewFeesForm(student.id));

        btnLogout.addActionListener(e -> {
            new LoginForm();
            dispose();
        });

        // --- ADD TO GRID ---
        gridPanel.add(btnProfile);
        gridPanel.add(btnAttendance);
        gridPanel.add(btnResult);
        gridPanel.add(btnFees);
        gridPanel.add(btnLogout);
        gridPanel.add(new JLabel("")); // Spacer to fill the last empty slot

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