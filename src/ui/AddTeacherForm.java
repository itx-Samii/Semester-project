package ui;

import javax.swing.*;
import java.awt.*;
import java.io.*;

public class AddTeacherForm extends JFrame {
    private JTextField idField, nameField, passField, classField;
    private JButton saveBtn;

    public AddTeacherForm() {
        setTitle("Add Teacher");
        setSize(500, 450); // Increased width for longer boxes
        setLocationRelativeTo(null);

        // --- DARK THEME STYLING ---
        Font labelFont = new Font("Segoe UI", Font.BOLD, 13);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);

        Color bgColor = Color.BLACK;           // Black Background
        Color textColor = Color.WHITE;         // White Text
        Color fieldColor = new Color(60, 60, 60); // Dark Grey Input Fields
        Color fieldText = Color.WHITE;         // White Typing Text
        Color btnColor = new Color(51, 102, 204); // Blue Button

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(bgColor);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Padding
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 1. Header Title
        JLabel titleLabel = new JLabel("Register New Teacher");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(textColor);

        gbc.gridx = 0; gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(titleLabel, gbc);

        // Reset for form fields
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;

        // 2. Teacher ID
        JLabel idLbl = new JLabel("Teacher ID:");
        idLbl.setFont(labelFont);
        idLbl.setForeground(textColor);

        idField = new JTextField();
        styleField(idField, fieldFont, fieldColor, fieldText);

        gbc.gridx = 0; gbc.gridy = 1;
        gbc.weightx = 0.0; // Label doesn't stretch
        mainPanel.add(idLbl, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0; // Field stretches
        mainPanel.add(idField, gbc);

        // 3. Name
        JLabel nameLbl = new JLabel("Full Name:");
        nameLbl.setFont(labelFont);
        nameLbl.setForeground(textColor);

        nameField = new JTextField();
        styleField(nameField, fieldFont, fieldColor, fieldText);

        gbc.gridx = 0; gbc.gridy = 2;
        gbc.weightx = 0.0;
        mainPanel.add(nameLbl, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        mainPanel.add(nameField, gbc);

        // 4. Password
        JLabel passLbl = new JLabel("Password:");
        passLbl.setFont(labelFont);
        passLbl.setForeground(textColor);

        passField = new JTextField();
        styleField(passField, fieldFont, fieldColor, fieldText);

        gbc.gridx = 0; gbc.gridy = 3;
        gbc.weightx = 0.0;
        mainPanel.add(passLbl, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        mainPanel.add(passField, gbc);

        // 5. Assign Class
        JLabel classLbl = new JLabel("Assign Class:");
        classLbl.setFont(labelFont);
        classLbl.setForeground(textColor);

        classField = new JTextField();
        styleField(classField, fieldFont, fieldColor, fieldText);

        gbc.gridx = 0; gbc.gridy = 4;
        gbc.weightx = 0.0;
        mainPanel.add(classLbl, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        mainPanel.add(classField, gbc);

        // 6. Save Button
        saveBtn = new JButton("Save Teacher");
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        saveBtn.setBackground(btnColor);
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFocusPainted(false);
        saveBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        gbc.gridx = 0; gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(25, 10, 10, 10); // More top padding
        mainPanel.add(saveBtn, gbc);

        add(mainPanel);

        // --- LOGIC ---
        saveBtn.addActionListener(e -> {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String pass = passField.getText().trim();
            String cls = classField.getText().trim();

            if (id.isEmpty() || name.isEmpty() || pass.isEmpty() || cls.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields required!");
                return;
            }

            if (isIdTaken(id)) {
                JOptionPane.showMessageDialog(this, "Error: Teacher ID already exists!");
                return;
            }

            try (FileWriter fw = new FileWriter("teachers.txt", true);
                 PrintWriter pw = new PrintWriter(fw)) {
                pw.println(id + "|" + name + "|" + pass + "|" + cls);
                JOptionPane.showMessageDialog(this, "Teacher Added! Class '" + cls + "' is now available.");
                dispose();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });

        setVisible(true);
    }

    // Helper to style text fields consistently
    private void styleField(JTextField field, Font font, Color bg, Color fg) {
        field.setFont(font);
        field.setBackground(bg);
        field.setForeground(fg);
        field.setCaretColor(Color.WHITE);
        field.setPreferredSize(new Dimension(field.getPreferredSize().width, 26)); // Fix height
    }

    private boolean isIdTaken(String id) {
        try (BufferedReader br = new BufferedReader(new FileReader("teachers.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length > 0 && parts[0].equals(id)) return true;
            }
        } catch (Exception e) {}
        return false;
    }
}