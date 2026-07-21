package com.radha.todolist;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Controls the task list and applies application business rules.
 */
public class TaskManager {
    private final List<Task> tasks;
    private int nextId;

    public TaskManager() {
        this.tasks = new ArrayList<>();
        this.nextId = 1;
    }

    public void replaceAll(List<Task> loadedTasks) {
        tasks.clear();
        tasks.addAll(loadedTasks);
        nextId = tasks.stream().mapToInt(Task::getId).max().orElse(0) + 1;
    }

    public Task createTask(String title, String description, LocalDate dueDate) {
        Task task = new Task(nextId++, title, description, dueDate, false);
        tasks.add(task);
        return task;
    }

    public void updateTask(Task task, String title, String description, LocalDate dueDate) {
        task.setTitle(title);
        task.setDescription(description);
        task.setDueDate(dueDate);
    }

    public void markCompleted(Task task, boolean completed) {
        task.setCompleted(completed);
    }

    public boolean deleteTask(Task task) {
        return tasks.remove(task);
    }

    public List<Task> getAllTasks() {
        return Collections.unmodifiableList(tasks);
    }

    public List<Task> getCompletedTasks() {
        List<Task> completed = new ArrayList<>();
        for (Task task : tasks) {
            if (task.isCompleted()) completed.add(task);
        }
        return completed;
    }

    public List<Task> getPendingTasks() {
    List<Task> pending = new ArrayList<>();

    for (Task task : tasks) {
        if (!task.isCompleted()) {
            pending.add(task);
        }
    }

    return pending;
}

    public Optional<Task> findById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) return Optional.of(task);
        }
        return Optional.empty();
    }
}
