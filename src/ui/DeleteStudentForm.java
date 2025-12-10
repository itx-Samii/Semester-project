package ui;

import javax.swing.*;
import java.awt.*;
import storage.StudentStorage;
import storage.AttendanceStorage;
import storage.FeeStorage;
import storage.ResultStorage;
import storage.ParentStorage;

public class DeleteStudentForm extends JFrame {
    private JTextField idField;
    private JButton deleteBtn;

    public DeleteStudentForm() {
        setTitle("Delete Student");
        setSize(400, 250); // Adjusted size for better proportions
        setLocationRelativeTo(null);

        // --- DARK THEME STYLING ---
        Font labelFont = new Font("Segoe UI", Font.BOLD, 13);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);

        Color bgColor = Color.BLACK;           // Black Background
        Color textColor = Color.WHITE;         // White Text
        Color fieldColor = new Color(60, 60, 60); // Dark Grey Input Fields
        Color fieldText = Color.WHITE;         // White Typing Text
        Color btnColor = new Color(204, 0, 0); // Red Button for Delete (Warning color)

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(bgColor);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Padding
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 1. Header Title
        JLabel titleLabel = new JLabel("Delete Student Record");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(textColor);

        gbc.gridx = 0; gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(titleLabel, gbc);

        // Reset for form fields
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;

        // 2. Student ID Label & Field
        JLabel idLbl = new JLabel("Enter Student ID:");
        idLbl.setFont(labelFont);
        idLbl.setForeground(textColor);

        idField = new JTextField();
        styleField(idField, fieldFont, fieldColor, fieldText);

        gbc.gridx = 0; gbc.gridy = 1;
        gbc.weightx = 0.0;
        mainPanel.add(idLbl, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        mainPanel.add(idField, gbc);

        // 3. Delete Button
        deleteBtn = new JButton("Permanently Delete");
        deleteBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        deleteBtn.setBackground(btnColor);
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.setFocusPainted(false);
        deleteBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        gbc.gridx = 0; gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(25, 10, 10, 10); // Top padding
        mainPanel.add(deleteBtn, gbc);

        add(mainPanel);

        // --- LOGIC ---
        deleteBtn.addActionListener(e -> {
            try {
                String input = idField.getText().trim();
                if (input.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter an ID.");
                    return;
                }

                int id = Integer.parseInt(input);

                // Confirm before deleting
                int confirm = JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to delete Student ID " + id + "?\nThis will remove all grades, fees, and attendance.",
                        "Confirm Deletion",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE);

                if (confirm == JOptionPane.YES_OPTION) {
                    StudentStorage.deleteById(id);
                    AttendanceStorage.deleteByStudentId(id);
                    FeeStorage.deleteByStudentId(id);
                    ResultStorage.deleteByStudentId(id);
                    ParentStorage.deleteByChildId(id);

                    JOptionPane.showMessageDialog(this, "Student and related records deleted.");
                    dispose();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID format. Please enter a number.");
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
        field.setPreferredSize(new Dimension(field.getPreferredSize().width, 28)); // Fix height
    }
}