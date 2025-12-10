package ui;

import javax.swing.*;
import java.awt.*;
import storage.StudentStorage;
import model.Student;
import storage.TeacherStorage;
import model.Teacher;
import storage.ParentStorage;

public class LoginForm extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleBox;
    private JButton loginButton;

    public LoginForm() {
        setTitle("School Management System - Login");
        setSize(420, 430);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // ===== BLACK BACKGROUND =====
        JPanel bg = new JPanel(new GridBagLayout());
        bg.setBackground(Color.BLACK);

        // ===== CARD PANEL =====
        JPanel card = new JPanel(new GridBagLayout());
        card.setPreferredSize(new Dimension(330, 330));
        card.setBackground(new Color(25, 25, 25)); // dark grey for contrast
        card.setBorder(BorderFactory.createLineBorder(new Color(70, 70, 70), 2));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 10, 10, 10);
        c.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);

        // ===== LOGIN TITLE (TOP) =====
        JLabel title = new JLabel("LOGIN", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);

        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;
        c.insets = new Insets(15, 10, 25, 10);
        card.add(title, c);

        c.gridwidth = 1;
        c.insets = new Insets(10, 10, 10, 10);

        // ===== ROLE LABEL =====
        JLabel roleLbl = new JLabel("Role:");
        roleLbl.setFont(labelFont);
        roleLbl.setForeground(Color.WHITE);

        roleBox = new JComboBox<>(new String[]{"Admin", "Teacher", "Student", "Parent"});
        roleBox.setFont(fieldFont);
        roleBox.setBackground(new Color(50, 50, 50));
        roleBox.setForeground(Color.WHITE);
        roleBox.setBorder(BorderFactory.createLineBorder(new Color(100, 100, 100)));

        c.gridy = 1; c.gridx = 0;
        card.add(roleLbl, c);
        c.gridx = 1;
        card.add(roleBox, c);

        // ===== USER ID =====
        JLabel userLbl = new JLabel("User ID:");
        userLbl.setFont(labelFont);
        userLbl.setForeground(Color.WHITE);

        usernameField = new JTextField(15);
        usernameField.setFont(fieldFont);
        usernameField.setBackground(new Color(50, 50, 50));
        usernameField.setForeground(Color.WHITE);
        usernameField.setCaretColor(Color.WHITE);
        usernameField.setBorder(BorderFactory.createLineBorder(new Color(100, 100, 100)));

        c.gridy = 2; c.gridx = 0;
        card.add(userLbl, c);
        c.gridx = 1;
        card.add(usernameField, c);

        // ===== PASSWORD =====
        JLabel passLbl = new JLabel("Password:");
        passLbl.setFont(labelFont);
        passLbl.setForeground(Color.WHITE);

        passwordField = new JPasswordField(15);
        passwordField.setFont(fieldFont);
        passwordField.setBackground(new Color(50, 50, 50));
        passwordField.setForeground(Color.WHITE);
        passwordField.setCaretColor(Color.WHITE);
        passwordField.setBorder(BorderFactory.createLineBorder(new Color(100, 100, 100)));

        c.gridy = 3; c.gridx = 0;
        card.add(passLbl, c);
        c.gridx = 1;
        card.add(passwordField, c);

        // ===== LOGIN BUTTON =====
        loginButton = new JButton("Login");
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        loginButton.setBackground(new Color(30, 144, 255));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Hover effect
        loginButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                loginButton.setBackground(new Color(20, 120, 230));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                loginButton.setBackground(new Color(30, 144, 255));
            }
        });

        c.gridy = 4;
        c.gridx = 0;
        c.gridwidth = 2;
        c.insets = new Insets(30, 10, 10, 10);
        card.add(loginButton, c);

        bg.add(card);
        add(bg);

        // ===== SAME LOGIN LOGIC (UNCHANGED) =====
        loginButton.addActionListener(e -> {
            String role = (String) roleBox.getSelectedItem();
            String user = usernameField.getText().trim();
            String pass = new String(passwordField.getPassword());

            switch (role) {
                case "Admin":
                    if (user.equals("admin") && pass.equals("admin123")) {
                        new AdminDashboard();
                        dispose();
                    } else JOptionPane.showMessageDialog(this, "Invalid admin credentials");
                    break;

                case "Teacher":
                    try {
                        int id = Integer.parseInt(user);
                        Teacher t = TeacherStorage.findById(id);
                        if (t != null && t.password.equals(pass)) {
                            new TeacherDashboard(t);
                            dispose();
                        } else JOptionPane.showMessageDialog(this, "Invalid teacher credentials");
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(this, "Enter numeric ID");
                    }
                    break;

                case "Student":
                    try {
                        int id = Integer.parseInt(user);
                        Student s = StudentStorage.findById(id);
                        if (s != null && s.password.equals(pass)) {
                            new StudentDashboard(s);
                            dispose();
                        } else JOptionPane.showMessageDialog(this, "Invalid student credentials");
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(this, "Enter numeric ID");
                    }
                    break;

                case "Parent":
                    try {
                        int id = Integer.parseInt(user);
                        var p = ParentStorage.findByChildId(id);
                        if (p != null && p.password.equals(pass)) {
                            new ParentDashboard(id);
                            dispose();
                        } else JOptionPane.showMessageDialog(this, "Invalid parent credentials");
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(this, "Enter numeric ID");
                    }
                    break;
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new javax.swing.plaf.nimbus.NimbusLookAndFeel());
        } catch (Exception e) {}

        SwingUtilities.invokeLater(LoginForm::new);
    }
}
