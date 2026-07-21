package com.radha.todolist;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

/**
 * Main graphical user interface for the ToDo List application.
 */
public class MainFrame extends JFrame {
    private final TaskManager taskManager;
    private final TaskFileStorage storage;
    private final TaskTableModel tableModel;
    private final JTable taskTable;
    private final JComboBox<String> filterComboBox;
    private final JLabel statusLabel;

    public MainFrame() {
        super("CS 3354 ToDo List");
        this.taskManager = new TaskManager();
        this.storage = new TaskFileStorage(Path.of("data", "tasks.txt"));
        this.tableModel = new TaskTableModel();
        this.taskTable = new JTable(tableModel);
        this.filterComboBox = new JComboBox<>(new String[]{"All Tasks", "Completed Tasks", "Pending Tasks"});
        this.statusLabel = new JLabel("Ready");

        loadTasksFromFile();
        buildLayout();
        refreshTable();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 500);
        setLocationRelativeTo(null);
    }

    private void buildLayout() {
        JLabel title = new JLabel("ToDo List Manager");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(12, 12, 8, 12));
        topPanel.add(title, BorderLayout.WEST);

        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        filterPanel.add(new JLabel("Display:"));
        filterPanel.add(filterComboBox);
        filterComboBox.addActionListener(e -> refreshTable());
        topPanel.add(filterPanel, BorderLayout.EAST);

        taskTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taskTable.setAutoCreateRowSorter(true);
        taskTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        taskTable.getColumnModel().getColumn(1).setPreferredWidth(160);
        taskTable.getColumnModel().getColumn(2).setPreferredWidth(360);
        taskTable.getColumnModel().getColumn(3).setPreferredWidth(100);
        taskTable.getColumnModel().getColumn(4).setPreferredWidth(80);

        JScrollPane scrollPane = new JScrollPane(taskTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        JButton addButton = new JButton("Add Task");
        JButton editButton = new JButton("Edit Task");
        JButton completeButton = new JButton("Mark Complete/Incomplete");
        JButton deleteButton = new JButton("Delete Task");
        JButton saveButton = new JButton("Save Now");

        addButton.addActionListener(e -> addTask());
        editButton.addActionListener(e -> editTask());
        completeButton.addActionListener(e -> toggleCompleted());
        deleteButton.addActionListener(e -> deleteTask());
        saveButton.addActionListener(e -> saveTasksToFile());

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(completeButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(saveButton);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(buttonPanel, BorderLayout.CENTER);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(0, 12, 10, 12));
        bottomPanel.add(statusLabel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void loadTasksFromFile() {
        try {
            List<Task> loadedTasks = storage.loadTasks();
            taskManager.replaceAll(loadedTasks);
            statusLabel.setText("Loaded " + loadedTasks.size() + " task(s).");
        } catch (IOException ex) {
            showError("Could not load tasks: " + ex.getMessage());
        }
    }

    private void saveTasksToFile() {
        try {
            storage.saveTasks(taskManager.getAllTasks());
            statusLabel.setText("Saved " + taskManager.getAllTasks().size() + " task(s) to data/tasks.txt.");
        } catch (IOException ex) {
            showError("Could not save tasks: " + ex.getMessage());
        }
    }

    private void addTask() {
        TaskDialog dialog = new TaskDialog(this, "Add Task", null);
        dialog.setVisible(true);
        if (dialog.isConfirmed()) {
            taskManager.createTask(dialog.getTaskTitle(), dialog.getTaskDescription(), dialog.getDueDate());
            refreshTable();
            saveTasksToFile();
        }
    }

    private void editTask() {
        Task selected = getSelectedTask();
        if (selected == null) return;

        TaskDialog dialog = new TaskDialog(this, "Edit Task", selected);
        dialog.setVisible(true);
        if (dialog.isConfirmed()) {
            taskManager.updateTask(selected, dialog.getTaskTitle(), dialog.getTaskDescription(), dialog.getDueDate());
            refreshTable();
            saveTasksToFile();
        }
    }

    private void toggleCompleted() {
        Task selected = getSelectedTask();
        if (selected == null) return;
        taskManager.markCompleted(selected, !selected.isCompleted());
        refreshTable();
        saveTasksToFile();
    }

    private void deleteTask() {
        Task selected = getSelectedTask();
        if (selected == null) return;

        int answer = JOptionPane.showConfirmDialog(this,
                "Delete selected task?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) {
            taskManager.deleteTask(selected);
            refreshTable();
            saveTasksToFile();
        }
    }

    private Task getSelectedTask() {
        int viewRow = taskTable.getSelectedRow();
        if (viewRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a task first.", "No Selection", JOptionPane.INFORMATION_MESSAGE);
            return null;
        }
        int modelRow = taskTable.convertRowIndexToModel(viewRow);
        return tableModel.getTaskAt(modelRow);
    }

    private void refreshTable() {
    String selected = (String) filterComboBox.getSelectedItem();

    if ("Completed Tasks".equals(selected)) {
        tableModel.setTasks(taskManager.getCompletedTasks());
    } else if ("Pending Tasks".equals(selected)) {
        tableModel.setTasks(taskManager.getPendingTasks());
    } else {
        tableModel.setTasks(taskManager.getAllTasks());
    }
}

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
        statusLabel.setText(message);
    }
}
