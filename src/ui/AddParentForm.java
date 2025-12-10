package ui;

import javax.swing.*;
import java.awt.*;
import java.io.*;

public class AddParentForm extends JFrame {
    private JTextField childIdField, passwordField;
    private JButton saveBtn;

    public AddParentForm() {
        setTitle("Register Parent");
        setSize(400, 300);
        setLocationRelativeTo(null);

        // --- DARK THEME STYLING ---
        Font labelFont = new Font("Segoe UI", Font.BOLD, 13);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);

        Color bgColor = Color.BLACK;           // Black Background
        Color textColor = Color.WHITE;         // White Text
        Color fieldColor = new Color(60, 60, 60); // Dark Grey Input Fields
        Color fieldText = Color.WHITE;         // White Typing Text
        Color btnColor = new Color(51, 102, 204); // Blue Button (Pops on black)

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(bgColor);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 1. Header Title
        JLabel titleLabel = new JLabel("Register Parent Account");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(textColor); // White

        gbc.gridx = 0; gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(titleLabel, gbc);

        // Reset for form fields
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;

        // 2. Child Student ID
        JLabel idLbl = new JLabel("Child Student ID:");
        idLbl.setFont(labelFont);
        idLbl.setForeground(textColor); // White

        childIdField = new JTextField(15);
        childIdField.setFont(fieldFont);
        childIdField.setBackground(fieldColor); // Dark Field
        childIdField.setForeground(fieldText);  // White Text
        childIdField.setCaretColor(Color.WHITE); // White Cursor

        gbc.gridx = 0; gbc.gridy = 1; mainPanel.add(idLbl, gbc);
        gbc.gridx = 1; mainPanel.add(childIdField, gbc);

        // 3. Parent Password
        JLabel passLbl = new JLabel("Parent Password:");
        passLbl.setFont(labelFont);
        passLbl.setForeground(textColor); // White

        passwordField = new JTextField(15);
        passwordField.setFont(fieldFont);
        passwordField.setBackground(fieldColor); // Dark Field
        passwordField.setForeground(fieldText);
        passwordField.setCaretColor(Color.WHITE);

        gbc.gridx = 0; gbc.gridy = 2; mainPanel.add(passLbl, gbc);
        gbc.gridx = 1; mainPanel.add(passwordField, gbc);

        // 4. Save Button
        saveBtn = new JButton("Register Parent");
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        saveBtn.setBackground(btnColor);
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFocusPainted(false);
        saveBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 10, 10, 10);
        mainPanel.add(saveBtn, gbc);

        add(mainPanel);

        // --- LOGIC (Unchanged) ---
        saveBtn.addActionListener(e -> {
            String childId = childIdField.getText().trim();
            String pass = passwordField.getText().trim();

            if (childId.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields required!");
                return;
            }

            if (isParentExists(childId)) {
                JOptionPane.showMessageDialog(this, "Error: Parent account already exists for this Student ID!");
                return;
            }

            try (FileWriter fw = new FileWriter("parents.txt", true);
                 PrintWriter pw = new PrintWriter(fw)) {
                pw.println(childId + "|" + pass);
                JOptionPane.showMessageDialog(this, "Parent Registered Successfully");
                dispose();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });

        setVisible(true);
    }

    private boolean isParentExists(String childId) {
        try (BufferedReader br = new BufferedReader(new FileReader("parents.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length > 0 && parts[0].equals(childId)) return true;
            }
        } catch (Exception e) {}
        return false;
    }
}