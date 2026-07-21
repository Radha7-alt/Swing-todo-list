package com.radha.todolist;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Saves and loads tasks using a tab-separated text file.
 */
public class TaskFileStorage {
    private final Path filePath;

    public TaskFileStorage(Path filePath) {
        this.filePath = filePath;
    }

    public List<Task> loadTasks() throws IOException {
        List<Task> tasks = new ArrayList<>();
        if (!Files.exists(filePath)) return tasks;

        try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split("\\t", -1);
                if (parts.length < 5) continue;
                try {
                    int id = Integer.parseInt(parts[0]);
                    String title = unescape(parts[1]);
                    String description = unescape(parts[2]);
                    LocalDate dueDate = Task.parseDateOrNull(parts[3]);
                    boolean completed = Boolean.parseBoolean(parts[4]);
                    tasks.add(new Task(id, title, description, dueDate, completed));
                } catch (RuntimeException ignoredBadLine) {
                    // Skip invalid saved lines so one corrupted line does not crash the app.
                }
            }
        }
        return tasks;
    }

    public void saveTasks(List<Task> tasks) throws IOException {
        Path parent = filePath.getParent();
        if (parent != null) Files.createDirectories(parent);

        try (BufferedWriter writer = Files.newBufferedWriter(filePath, StandardCharsets.UTF_8)) {
            for (Task task : tasks) {
                writer.write(task.getId() + "\t"
                        + escape(task.getTitle()) + "\t"
                        + escape(task.getDescription()) + "\t"
                        + task.getDueDateText() + "\t"
                        + task.isCompleted());
                writer.newLine();
            }
        }
    }

    private static String escape(String text) {
        if (text == null) return "";
        return text.replace("\\", "\\\\").replace("\t", "\\t").replace("\n", "\\n").replace("\r", "");
    }

    private static String unescape(String text) {
        StringBuilder result = new StringBuilder();
        boolean escaping = false;
        for (char ch : text.toCharArray()) {
            if (escaping) {
                if (ch == 't') result.append('\t');
                else if (ch == 'n') result.append('\n');
                else result.append(ch);
                escaping = false;
            } else if (ch == '\\') {
                escaping = true;
            } else {
                result.append(ch);
            }
        }
        if (escaping) result.append('\\');
        return result.toString();
    }
}
