package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import storage.StudentStorage;
import model.Student;
import java.util.List;
import java.awt.*;

public class ViewStudentsForm extends JFrame {

    // --- COLORS & FONTS ---
    private final Color bgColor = Color.BLACK;
    private final Color textColor = Color.WHITE;
    private final Color btnColor = new Color(51, 102, 204); // Blue
    private final Color tableBg = new Color(60, 60, 60);    // Dark Grey rows
    private final Color headerBg = new Color(40, 40, 40);   // Darker Header
    private final Color fieldColor = new Color(60, 60, 60);
    private final Font font = new Font("Segoe UI", Font.PLAIN, 14);

    private JTable table;
    private JTextField searchField;
    private JComboBox<String> criteriaBox;
    private String teacherClassLimit;

    // Constructor
    public ViewStudentsForm(String limitClass) {
        this.teacherClassLimit = limitClass;
        String title = limitClass.isEmpty() ? "All Students (Admin)" : "My Students - Class " + limitClass;

        setTitle(title);
        setSize(800, 500); // Increased size
        setLocationRelativeTo(null);

        // Main Container
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(bgColor);

        // --- 1. TOP PANEL (Search) ---
        JPanel topPanel = new JPanel();
        topPanel.setBackground(bgColor);
        topPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));

        JLabel searchLabel = new JLabel("Search By: ");
        searchLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        searchLabel.setForeground(textColor);

        String[] options = {"Name", "ID", "Class"};
        criteriaBox = new JComboBox<>(options);
        criteriaBox.setFont(font);
        criteriaBox.setBackground(Color.WHITE);

        searchField = new JTextField(15);
        searchField.setFont(font);
        searchField.setBackground(fieldColor);
        searchField.setForeground(textColor);
        searchField.setCaretColor(Color.WHITE);
        searchField.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        JButton searchBtn = new JButton("Search");
        styleButton(searchBtn, btnColor);

        JButton refreshBtn = new JButton("Refresh");
        styleButton(refreshBtn, new Color(80, 80, 80)); // Grey

        topPanel.add(searchLabel);
        topPanel.add(criteriaBox);
        topPanel.add(searchField);
        topPanel.add(searchBtn);
        topPanel.add(refreshBtn);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        // --- 2. TABLE ---
        String[] cols = {"ID", "Name", "Class", "Password"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        table = new JTable(model);

        // Load Data
        loadData(model, "");

        // Apply Dark Theme
        styleTable(table);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(bgColor);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // --- 3. BOTTOM PANEL ---
        JPanel bottom = new JPanel();
        bottom.setBackground(bgColor);
        bottom.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

        JButton closeBtn = new JButton("Close");
        styleButton(closeBtn, new Color(80, 80, 80));
        closeBtn.addActionListener(e -> dispose());
        bottom.add(closeBtn);

        mainPanel.add(bottom, BorderLayout.SOUTH);

        // --- ACTIONS ---
        searchBtn.addActionListener(e -> {
            String term = searchField.getText().trim();
            if (term.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter text to search.");
                return;
            }
            loadData(model, term);
        });

        refreshBtn.addActionListener(e -> {
            searchField.setText("");
            loadData(model, "");
        });

        add(mainPanel);
        setVisible(true);
    }

    private void loadData(DefaultTableModel model, String searchTerm) {
        model.setRowCount(0);
        List<Student> allStudents = StudentStorage.loadAll();
        String criteria = (String) criteriaBox.getSelectedItem();
        boolean found = false;

        for (Student s : allStudents) {
            // Teacher Filter
            if (teacherClassLimit != null && !teacherClassLimit.isEmpty() && !s.className.equalsIgnoreCase(teacherClassLimit)) {
                continue;
            }

            // Search Filter
            if (!searchTerm.isEmpty()) {
                boolean match = false;
                if (criteria.equals("ID") && String.valueOf(s.id).equals(searchTerm)) match = true;
                else if (criteria.equals("Name") && s.name.toLowerCase().contains(searchTerm.toLowerCase())) match = true;
                else if (criteria.equals("Class") && s.className.equalsIgnoreCase(searchTerm)) match = true;

                if (!match) continue;
            }

            model.addRow(new Object[]{s.id, s.name, s.className, s.password});
            found = true;
        }

        if (!found && !searchTerm.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No students found matching your search.");
        }
    }

    // --- HELPER STYLING METHODS ---

    private void styleTable(JTable table) {
        table.setBackground(tableBg);
        table.setForeground(textColor);
        table.setSelectionBackground(btnColor);
        table.setSelectionForeground(Color.WHITE);
        table.setGridColor(new Color(100, 100, 100));
        table.setRowHeight(28);
        table.setFont(font);
        table.setShowVerticalLines(false);

        JTableHeader header = table.getTableHeader();
        header.setBackground(headerBg);
        header.setForeground(textColor);
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80)));
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(100, 32));
    }
}