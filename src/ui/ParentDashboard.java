package ui;

import javax.swing.*;
import java.awt.*;
import storage.StudentStorage;
import model.Student;

public class ParentDashboard extends JFrame {

    // --- COLORS & FONTS ---
    private final Color bgColor = Color.BLACK;
    private final Color btnColor = new Color(51, 102, 204); // Blue
    private final Color logoutColor = new Color(204, 0, 0); // Red
    private final Color textColor = Color.WHITE;
    private final Font btnFont = new Font("Segoe UI", Font.BOLD, 14);

    public ParentDashboard(int childId) {
        // Fetch Child Name
        Student s = StudentStorage.findById(childId);
        String childName = (s == null) ? "Unknown" : s.name;

        setTitle("Parent Portal - Child: " + childName);
        setSize(600, 450); // Increased size for better layout
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main Container
        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(bgColor);

        // --- 1. HEADER TITLE ---
        JLabel titleLabel = new JLabel("Parent Portal: " + childName, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(textColor);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        mainContainer.add(titleLabel, BorderLayout.NORTH);

        // --- 2. GRID PANEL (Buttons) ---
        JPanel gridPanel = new JPanel(new GridLayout(4, 2, 15, 15)); // 4 rows, 2 cols
        gridPanel.setBackground(bgColor);
        gridPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 30, 40));

        // Create Buttons
        JButton btnProfile = createButton("View Child Profile", btnColor);
        JButton btnAttendance = createButton("View Attendance", btnColor);
        JButton btnResult = createButton("View Result", btnColor);
        JButton btnFees = createButton("View Fees", btnColor);
        JButton btnComplaint = createButton("Send Complaint", btnColor);
        JButton btnInbox = createButton("Inbox", btnColor);
        JButton btnLogout = createButton("Logout", logoutColor);

        // --- ACTIONS ---
        btnProfile.addActionListener(e -> {
            Student st = StudentStorage.findById(childId);
            if (st != null) {
                String msg = "ID: " + st.id + "\nName: " + st.name + "\nClass: " + st.className;
                JOptionPane.showMessageDialog(this, msg, "Student Profile", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Child not found.");
            }
        });

        btnAttendance.addActionListener(e -> new ViewAttendanceForm(childId));
        btnResult.addActionListener(e -> new ViewResultsForm(childId));
        btnFees.addActionListener(e -> new ViewFeesForm(childId));

        // Define Sender Signature for Messages
        String senderSig = "Parent of " + childName + " (ID: " + childId + ")";
        btnComplaint.addActionListener(e -> new SendMessageForm(senderSig));
        btnInbox.addActionListener(e -> new ViewMessagesForm(false, senderSig));

        btnLogout.addActionListener(e -> {
            new LoginForm();
            dispose();
        });

        // --- ADD TO GRID ---
        gridPanel.add(btnProfile);
        gridPanel.add(btnAttendance);
        gridPanel.add(btnResult);
        gridPanel.add(btnFees);
        gridPanel.add(btnComplaint);
        gridPanel.add(btnInbox);
        gridPanel.add(btnLogout);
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