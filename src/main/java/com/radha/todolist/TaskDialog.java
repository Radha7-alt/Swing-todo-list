package com.radha.todolist;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

/**
 * Dialog used to create or edit a task.
 */
public class TaskDialog extends JDialog {
    private final JTextField titleField;
    private final JTextArea descriptionArea;
    private final JTextField dueDateField;
    private boolean confirmed;

    public TaskDialog(Frame owner, String dialogTitle, Task existingTask) {
        super(owner, dialogTitle, true);
        this.titleField = new JTextField(25);
        this.descriptionArea = new JTextArea(5, 25);
        this.dueDateField = new JTextField(25);
        this.confirmed = false;

        if (existingTask != null) {
            titleField.setText(existingTask.getTitle());
            descriptionArea.setText(existingTask.getDescription());
            dueDateField.setText(existingTask.getDueDateText());
        }

        buildLayout();
        pack();
        setLocationRelativeTo(owner);
    }

    private void buildLayout() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Title:"), gbc);
        gbc.gridx = 1;
        formPanel.add(titleField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Description:"), gbc);
        gbc.gridx = 1;
        formPanel.add(new JScrollPane(descriptionArea), gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Due Date:"), gbc);
        gbc.gridx = 1;
        formPanel.add(dueDateField, gbc);

        JLabel dateHint = new JLabel("Use yyyy-MM-dd, or leave blank.");
        dateHint.setFont(dateHint.getFont().deriveFont(Font.ITALIC, 11f));
        gbc.gridx = 1; gbc.gridy = 3;
        formPanel.add(dateHint, gbc);

        JButton saveButton = new JButton("Save");
        JButton cancelButton = new JButton("Cancel");
        saveButton.addActionListener(e -> onSave());
        cancelButton.addActionListener(e -> dispose());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void onSave() {
        try {
            validateInput();
            confirmed = true;
            dispose();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid Task", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void validateInput() {
        if (getTaskTitle().isBlank()) throw new IllegalArgumentException("Title is required.");
        Task.parseDateOrNull(getDueDateText());
    }

    public boolean isConfirmed() { return confirmed; }
    public String getTaskTitle() { return titleField.getText().trim(); }
    public String getTaskDescription() { return descriptionArea.getText().trim(); }
    public String getDueDateText() { return dueDateField.getText().trim(); }
    public LocalDate getDueDate() { return Task.parseDateOrNull(getDueDateText()); }
}
