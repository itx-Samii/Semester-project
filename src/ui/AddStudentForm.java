package ui;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.HashSet;
import java.util.Set;

public class AddStudentForm extends JFrame {
    private JTextField idField, nameField, passField;
    private JComboBox<String> classBox;
    private JButton saveBtn, refreshBtn;

    public AddStudentForm() {
        setTitle("Add Student (Admin)");
        setSize(450, 350);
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
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 1. Header Title
        JLabel titleLabel = new JLabel("Add New Student");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(textColor);

        gbc.gridx = 0; gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(titleLabel, gbc);

        // Reset for form fields
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;

        // 2. Student ID
        JLabel idLbl = new JLabel("Student ID:");
        idLbl.setFont(labelFont);
        idLbl.setForeground(textColor);

        idField = new JTextField(15);
        styleField(idField, fieldFont, fieldColor, fieldText);

        gbc.gridx = 0; gbc.gridy = 1; mainPanel.add(idLbl, gbc);
        gbc.gridx = 1; mainPanel.add(idField, gbc);

        // 3. Name
        JLabel nameLbl = new JLabel("Name:");
        nameLbl.setFont(labelFont);
        nameLbl.setForeground(textColor);

        nameField = new JTextField(15);
        styleField(nameField, fieldFont, fieldColor, fieldText);

        gbc.gridx = 0; gbc.gridy = 2; mainPanel.add(nameLbl, gbc);
        gbc.gridx = 1; mainPanel.add(nameField, gbc);

        // 4. Assign Class (Label)
        JLabel classLbl = new JLabel("Assign Class:");
        classLbl.setFont(labelFont);
        classLbl.setForeground(textColor);
        gbc.gridx = 0; gbc.gridy = 3; mainPanel.add(classLbl, gbc);

        // 4. Assign Class (Dropdown + Refresh)
        JPanel classPanel = new JPanel(new BorderLayout());
        classPanel.setBackground(bgColor); // Panel background black

        classBox = new JComboBox<>();
        classBox.setEditable(true);
        classBox.setFont(fieldFont);
        classBox.setBackground(Color.WHITE); // Dropdowns usually stay white/light grey for readability
        // To make dropdown dark is complex in Swing, keeping it standard is safer.

        refreshBtn = new JButton("↻");
        refreshBtn.setToolTipText("Reload classes");
        refreshBtn.setPreferredSize(new Dimension(45, 24));
        refreshBtn.setBackground(new Color(80, 80, 80)); // Dark Grey Button
        refreshBtn.setForeground(Color.WHITE);
        refreshBtn.setFocusPainted(false);

        classPanel.add(classBox, BorderLayout.CENTER);
        classPanel.add(refreshBtn, BorderLayout.EAST);

        gbc.gridx = 1; mainPanel.add(classPanel, gbc);

        // 5. Password
        JLabel passLbl = new JLabel("Password:");
        passLbl.setFont(labelFont);
        passLbl.setForeground(textColor);

        passField = new JTextField(15);
        styleField(passField, fieldFont, fieldColor, fieldText);

        gbc.gridx = 0; gbc.gridy = 4; mainPanel.add(passLbl, gbc);
        gbc.gridx = 1; mainPanel.add(passField, gbc);

        // 6. Save Button
        saveBtn = new JButton("Save Student");
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        saveBtn.setBackground(btnColor);
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFocusPainted(false);
        saveBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        gbc.gridx = 0; gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 10, 10, 10);
        mainPanel.add(saveBtn, gbc);

        add(mainPanel);

        // --- ACTIONS ---
        loadExistingClasses();

        refreshBtn.addActionListener(e -> loadExistingClasses());

        saveBtn.addActionListener(e -> {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String cls = (String) classBox.getSelectedItem();
            String pass = passField.getText().trim();

            if(id.isEmpty() || name.isEmpty() || cls == null || cls.trim().isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields required!");
                return;
            }

            if (isIdTaken(id)) {
                JOptionPane.showMessageDialog(this, "Error: Student ID already exists!");
                return;
            }

            try (FileWriter fw = new FileWriter("students.txt", true);
                 PrintWriter pw = new PrintWriter(fw)) {
                pw.println(id + "|" + name + "|" + cls.trim() + "|" + pass);
                JOptionPane.showMessageDialog(this, "Student Added to Class " + cls);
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
    }

    private void loadExistingClasses() {
        classBox.removeAllItems();
        Set<String> uniqueClasses = new HashSet<>();

        try (BufferedReader br = new BufferedReader(new FileReader("teachers.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 4) uniqueClasses.add(parts[3].trim());
            }
        } catch (Exception e) {}

        try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 3) uniqueClasses.add(parts[2].trim());
            }
        } catch (Exception e) {}

        for (String c : uniqueClasses) {
            if(!c.isEmpty()) classBox.addItem(c);
        }
    }

    private boolean isIdTaken(String id) {
        try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length > 0 && parts[0].equals(id)) return true;
            }
        } catch (Exception e) {}
        return false;
    }
}