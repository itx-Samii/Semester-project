package ui;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DeleteTeacherForm extends JFrame {
    private JTextField idField;
    private JButton deleteBtn;

    public DeleteTeacherForm() {
        setTitle("Delete Teacher");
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
        JLabel titleLabel = new JLabel("Delete Teacher Record");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(textColor);

        gbc.gridx = 0; gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(titleLabel, gbc);

        // Reset for form fields
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;

        // 2. Teacher ID Label & Field
        JLabel idLbl = new JLabel("Enter Teacher ID:");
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
            String targetId = idField.getText().trim();
            if (targetId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter an ID.");
                return;
            }

            // Confirm before deleting
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete Teacher ID " + targetId + "?\nThis cannot be undone.",
                    "Confirm Deletion",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

            if (confirm == JOptionPane.YES_OPTION) {
                deleteTeacher(targetId);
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

    private void deleteTeacher(String id) {
        File inputFile = new File("teachers.txt");
        List<String> lines = new ArrayList<>();
        boolean found = false;

        // 1. Read all lines
        try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length > 0 && parts[0].equals(id)) {
                    found = true; // Found the teacher, do NOT add to list (effectively deletes it)
                } else {
                    lines.add(line); // Keep other teachers
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error reading file.");
            return;
        }

        if (!found) {
            JOptionPane.showMessageDialog(this, "Teacher ID not found.");
            return;
        }

        // 2. Write back remaining lines
        try (PrintWriter pw = new PrintWriter(new FileWriter(inputFile))) {
            for (String line : lines) {
                pw.println(line);
            }
            JOptionPane.showMessageDialog(this, "Teacher Deleted Successfully.");
            dispose();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error updating file.");
        }
    }
}