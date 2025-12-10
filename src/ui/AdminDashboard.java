package ui;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    // --- COLORS & FONTS ---
    private final Color bgColor = Color.BLACK;
    private final Color btnColor = new Color(51, 102, 204); // Blue
    private final Color logoutColor = new Color(204, 0, 0); // Red
    private final Color textColor = Color.WHITE;
    private final Font btnFont = new Font("Segoe UI", Font.BOLD, 14);

    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(bgColor);

        // --- HEADER ---
        JLabel titleLabel = new JLabel("Admin Dashboard", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(textColor);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        mainContainer.add(titleLabel, BorderLayout.NORTH);

        // --- GRID PANEL ---
        JPanel gridPanel = new JPanel(new GridLayout(5, 3, 15, 15));
        gridPanel.setBackground(bgColor);
        gridPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 30, 30));

        // Buttons
        JButton btnAddTeacher = createButton("Add Teacher");
        JButton btnViewTeachers = createButton("View Teachers");
        JButton btnDeleteTeacher = createButton("Delete Teacher");

        JButton btnAddStudent = createButton("Add Student");
        JButton btnRegisterParent = createButton("Register Parent");
        JButton btnDeleteStudent = createButton("Delete Student");

        JButton btnViewStudents = createButton("View All Students");
        JButton btnViewAttendance = createButton("View Attendance");
        JButton btnSearchResult = createButton("Search Result");

        JButton btnAddFee = createButton("Add Fee");
        JButton btnEditFee = createButton("Edit Fee Status");
        JButton btnViewFees = createButton("View All Fees");

        JButton btnComplaints = createButton("Complaints / Inbox");
        JButton btnLogout = createButton("Logout");
        btnLogout.setBackground(logoutColor);

        // --- ACTIONS ---
        btnAddTeacher.addActionListener(e -> new AddTeacherForm());
        btnViewTeachers.addActionListener(e -> new ViewTeachersForm());
        btnDeleteTeacher.addActionListener(e -> new DeleteTeacherForm());

        btnAddStudent.addActionListener(e -> new AddStudentForm());
        btnRegisterParent.addActionListener(e -> new AddParentForm());
        btnDeleteStudent.addActionListener(e -> new DeleteStudentForm());

        btnViewStudents.addActionListener(e -> new ViewStudentsForm(""));
        btnViewAttendance.addActionListener(e -> new ViewAttendanceForm(""));

        // --- FIXED SEARCH RESULT LOGIC ---
        btnSearchResult.addActionListener(e -> {
            String input = JOptionPane.showInputDialog("Enter Student ID to Search:");
            if (input != null && !input.trim().isEmpty()) {
                try {
                    int id = Integer.parseInt(input.trim());
                    // Reuse the existing ViewResultsForm with an ID filter
                    new ViewResultsForm(id);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Please enter a valid numeric ID.");
                }
            }
        });

        btnAddFee.addActionListener(e -> new AddFeeForm());
        btnEditFee.addActionListener(e -> new EditFeeForm());
        btnViewFees.addActionListener(e -> new ViewFeesForm());

        btnComplaints.addActionListener(e -> new ViewMessagesForm(true));

        btnLogout.addActionListener(e -> {
            new LoginForm();
            dispose();
        });

        // Add to Grid
        gridPanel.add(btnAddTeacher); gridPanel.add(btnViewTeachers); gridPanel.add(btnDeleteTeacher);
        gridPanel.add(btnAddStudent); gridPanel.add(btnRegisterParent); gridPanel.add(btnDeleteStudent);
        gridPanel.add(btnViewStudents); gridPanel.add(btnViewAttendance); gridPanel.add(btnSearchResult);
        gridPanel.add(btnAddFee); gridPanel.add(btnEditFee); gridPanel.add(btnViewFees);
        gridPanel.add(btnComplaints); gridPanel.add(btnLogout); gridPanel.add(new JLabel(""));

        mainContainer.add(gridPanel, BorderLayout.CENTER);
        add(mainContainer);
        setVisible(true);
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(btnFont);
        btn.setBackground(btnColor);
        btn.setForeground(textColor);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}