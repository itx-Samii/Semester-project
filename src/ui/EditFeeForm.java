package ui;

import javax.swing.*;
import java.awt.*;
import storage.FeeStorage;

public class EditFeeForm extends JFrame {
    private JTextField idField;
    private JComboBox<String> statusBox;
    private JButton updateBtn, cancelBtn;

    public EditFeeForm() {
        setTitle("Edit Fee Status");
        setSize(400, 300); // Adjusted size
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
        JLabel titleLabel = new JLabel("Update Fee Status");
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

        // 3. Status Label & Dropdown
        JLabel statusLbl = new JLabel("Select New Status:");
        statusLbl.setFont(labelFont);
        statusLbl.setForeground(textColor);

        statusBox = new JComboBox<>(new String[]{"Paid", "Unpaid"});
        statusBox.setFont(fieldFont);
        statusBox.setBackground(Color.WHITE); // Standard white dropdown
        statusBox.setPreferredSize(new Dimension(statusBox.getPreferredSize().width, 28));

        gbc.gridx = 0; gbc.gridy = 2;
        gbc.weightx = 0.0;
        mainPanel.add(statusLbl, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        mainPanel.add(statusBox, gbc);

        // 4. Buttons Panel
        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        btnPanel.setBackground(bgColor);

        updateBtn = new JButton("Update Status");
        styleButton(updateBtn, btnColor);

        cancelBtn = new JButton("Cancel");
        styleButton(cancelBtn, new Color(80, 80, 80)); // Grey for Cancel

        btnPanel.add(updateBtn);
        btnPanel.add(cancelBtn);

        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(25, 10, 10, 10);
        mainPanel.add(btnPanel, gbc);

        add(mainPanel);

        // --- LOGIC ---
        updateBtn.addActionListener(e -> {
            try {
                String inputId = idField.getText().trim();
                if (inputId.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter an ID.");
                    return;
                }

                int id = Integer.parseInt(inputId);
                String newStatus = (String) statusBox.getSelectedItem();

                boolean success = FeeStorage.updateStatus(id, newStatus);

                if (success) {
                    JOptionPane.showMessageDialog(this, "Fee status updated to " + newStatus);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "No fee record found for Student ID " + id);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID format.");
            }
        });

        cancelBtn.addActionListener(e -> dispose());

        setVisible(true);
    }

    // Helper to style text fields
    private void styleField(JTextField field, Font font, Color bg, Color fg) {
        field.setFont(font);
        field.setBackground(bg);
        field.setForeground(fg);
        field.setCaretColor(Color.WHITE);
        field.setPreferredSize(new Dimension(field.getPreferredSize().width, 28));
    }

    // Helper to style buttons
    private void styleButton(JButton btn, Color bg) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}