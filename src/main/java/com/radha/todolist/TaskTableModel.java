package com.radha.todolist;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

/**
 * Table model that adapts Task objects for display in a Swing JTable.
 */
public class TaskTableModel extends AbstractTableModel {
    private final String[] columns = {"ID", "Title", "Description", "Due Date", "Completed"};
    private List<Task> tasks = new ArrayList<>();

    public void setTasks(List<Task> tasks) {
        this.tasks = new ArrayList<>(tasks);
        fireTableDataChanged();
    }

    public Task getTaskAt(int rowIndex) {
        if (rowIndex < 0 || rowIndex >= tasks.size()) return null;
        return tasks.get(rowIndex);
    }

    @Override
    public int getRowCount() { return tasks.size(); }

    @Override
    public int getColumnCount() { return columns.length; }

    @Override
    public String getColumnName(int column) { return columns[column]; }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return columnIndex == 4 ? Boolean.class : String.class;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Task task = tasks.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> String.valueOf(task.getId());
            case 1 -> task.getTitle();
            case 2 -> task.getDescription();
            case 3 -> task.getDueDateText();
            case 4 -> task.isCompleted();
            default -> "";
        };
    }
}
