package ui;

import javax.swing.*;
import java.awt.*;
import storage.FeeStorage;
import storage.StudentStorage;
import model.Fee;
import model.Student;

public class AddFeeForm extends JFrame {

    private JTextField idField, amountField;
    private JComboBox<String> statusBox;

    public AddFeeForm() {

        setTitle("Add Fee Record");
        setSize(420, 300); // ⬅ increased height
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // ===== HEADER =====
        JPanel header = new JPanel();
        header.setBackground(Color.BLACK);

        JLabel title = new JLabel("ADD FEE RECORD");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.add(title);

        // ===== MAIN PANEL =====
        JPanel main = new JPanel(new GridBagLayout());
        main.setBackground(Color.BLACK);

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 10, 10, 10);
        c.fill = GridBagConstraints.HORIZONTAL;

        JLabel idLabel = createLabel("Student ID:");
        JLabel amountLabel = createLabel("Amount:");
        JLabel statusLabel = createLabel("Status:");

        idField = createTextField();
        amountField = createTextField();

        statusBox = new JComboBox<>(new String[]{"Paid", "Unpaid"});
        styleCombo(statusBox);

        JButton saveBtn = createButton("Save");
        JButton cancelBtn = createButton("Cancel");

        // BUTTON PANEL
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        buttonPanel.setBackground(Color.BLACK);
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);

        // ===== GRID POSITIONS =====
        c.gridx = 0; c.gridy = 0; main.add(idLabel, c);
        c.gridx = 1; main.add(idField, c);

        c.gridx = 0; c.gridy = 1; main.add(amountLabel, c);
        c.gridx = 1; main.add(amountField, c);

        c.gridx = 0; c.gridy = 2; main.add(statusLabel, c);
        c.gridx = 1; main.add(statusBox, c);

        c.gridx = 0; c.gridy = 3; c.gridwidth = 2;
        main.add(buttonPanel, c);

        // ADD PANELS
        add(header, BorderLayout.NORTH);
        add(main, BorderLayout.CENTER);

        // EVENTS
        saveBtn.addActionListener(e -> saveFee());
        cancelBtn.addActionListener(e -> dispose());

        setVisible(true);
    }

    // ==== Styling Helpers ====

    private JLabel createLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
        return lbl;
    }

    private JTextField createTextField() {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        tf.setBackground(Color.DARK_GRAY);
        tf.setForeground(Color.WHITE);
        tf.setPreferredSize(new Dimension(180, 30));
        return tf;
    }

    private void styleCombo(JComboBox<String> cb) {
        cb.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        cb.setBackground(Color.DARK_GRAY);
        cb.setForeground(Color.WHITE);
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(Color.DARK_GRAY);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        btn.setPreferredSize(new Dimension(100, 35));
        return btn;
    }

    private void saveFee() {
        try {
            int id = Integer.parseInt(idField.getText());
            Student s = StudentStorage.findById(id);

            if (s == null) {
                JOptionPane.showMessageDialog(this, "Student not found");
                return;
            }

            float amount = Float.parseFloat(amountField.getText());
            FeeStorage.add(new Fee(id, s.name, s.className, amount, (String) statusBox.getSelectedItem()));

            JOptionPane.showMessageDialog(this, "Fee added successfully!");
            dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }
}
