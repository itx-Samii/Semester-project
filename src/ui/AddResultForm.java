package ui;

import javax.swing.*;
import java.awt.*;
import storage.ResultStorage;
import storage.StudentStorage;
import model.Result;
import model.Student;

public class AddResultForm extends JFrame {
    private JTextField idField, totalField, obtainedField;
    private JButton saveBtn;

    public AddResultForm() {
        setTitle("Add Result");
        setSize(400, 350);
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
        JLabel titleLabel = new JLabel("Add Student Result");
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

        // 3. Total Marks
        JLabel totalLbl = new JLabel("Total Marks:");
        totalLbl.setFont(labelFont);
        totalLbl.setForeground(textColor);

        totalField = new JTextField(15);
        styleField(totalField, fieldFont, fieldColor, fieldText);

        gbc.gridx = 0; gbc.gridy = 2; mainPanel.add(totalLbl, gbc);
        gbc.gridx = 1; mainPanel.add(totalField, gbc);

        // 4. Obtained Marks
        JLabel obtLbl = new JLabel("Obtained Marks:");
        obtLbl.setFont(labelFont);
        obtLbl.setForeground(textColor);

        obtainedField = new JTextField(15);
        styleField(obtainedField, fieldFont, fieldColor, fieldText);

        gbc.gridx = 0; gbc.gridy = 3; mainPanel.add(obtLbl, gbc);
        gbc.gridx = 1; mainPanel.add(obtainedField, gbc);

        // 5. Save Button
        saveBtn = new JButton("Save Result");
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        saveBtn.setBackground(btnColor);
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFocusPainted(false);
        saveBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 10, 10, 10);
        mainPanel.add(saveBtn, gbc);

        add(mainPanel);

        // --- LOGIC ---
        saveBtn.addActionListener(e -> saveResult());

        setVisible(true);
    }

    private void styleField(JTextField field, Font font, Color bg, Color fg) {
        field.setFont(font);
        field.setBackground(bg);
        field.setForeground(fg);
        field.setCaretColor(Color.WHITE);
    }

    private void saveResult() {
        try {
            String idText = idField.getText().trim();
            String totalText = totalField.getText().trim();
            String obtText = obtainedField.getText().trim();

            if (idText.isEmpty() || totalText.isEmpty() || obtText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields required!");
                return;
            }

            int id = Integer.parseInt(idText);
            Student s = StudentStorage.findById(id);

            if (s == null) {
                JOptionPane.showMessageDialog(this, "Error: Student ID not found");
                return;
            }

            float total = Float.parseFloat(totalText);
            float obtained = Float.parseFloat(obtText);

            if (obtained > total) {
                JOptionPane.showMessageDialog(this, "Obtained marks cannot be greater than Total marks!");
                return;
            }

            float percentage = (obtained / total) * 100f;
            char grade = (percentage >= 80) ? 'A' : (percentage >= 50) ? 'B' : 'F';

            ResultStorage.add(new Result(id, s.name, obtained, total, percentage, grade));

            JOptionPane.showMessageDialog(this, "Result Added Successfully.");
            dispose();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers.");
        }
    }
}