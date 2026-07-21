# CS 3354 Course Project Design Document

**Project Option:** ToDo List Application  
**Students:** Radha Kumari Yadav, Ananya Jaiswal, Sakshyam Tandukar, Jyoti Gurung 
**Course:** CS 3354 Object-Oriented Design and Programming  
**Due Date:** May 4

## 1. Project Description

The ToDo List application is a Java desktop program that helps users manage tasks. Users can create a task, update task information, mark a task as completed, delete a task, display all tasks, display only completed tasks, display pending (incomplete) tasks and save application data to a text file. The program uses Gradle for project management, Swing for the graphical user interface, Java Collection Framework classes for storing tasks in memory, and a tab-separated text file for persistent storage.

## 2. Required Functionalities Covered

| Requirement | How the Project Satisfies It |
|---|---|
| Create a task | User clicks **Add Task** and enters title, description, and optional due date. |
| Update a task | User selects an existing task and clicks **Edit Task**. |
| Mark a task as Completed | User selects a task and clicks **Mark Complete/Incomplete**. |
| Delete a task | User selects a task and confirms deletion. |
| Display list of tasks | Default table view shows all saved tasks. |
| Display completed tasks | Filter dropdown changes table to **Completed Tasks**. |
| Display pending tasks | Filter dropdown shows only tasks that are not completed. |
| Save data to a file | Tasks are saved to `data/tasks.txt` after changes and with **Save Now**. |
| Use Gradle | Project includes `build.gradle` and `settings.gradle`. |
| Use Swing GUI | GUI is implemented with `JFrame`, `JTable`, `JDialog`, `JButton`, and `JComboBox`. |

## 3. User-Defined Classes

| Class | Brief Description |
|---|---|
| `Task` | Entity class representing one task. Stores task information and validates required fields. |
| `TaskManager` | Controller/model-support class that manages the task collection and task operations. |
| `TaskFileStorage` | Persistence class that saves and loads tasks from a text file. |
| `TaskTableModel` | Swing table adapter that displays `Task` objects in a `JTable`. |
| `TaskDialog` | Swing dialog for adding and editing task details. |
| `MainFrame` | Main Swing window that connects the GUI to task operations. |
| `App` | Program entry point that starts the Swing application. |

## 4. CRC Card: Task

| Class | Task |
|---|---|
| Responsibilities | Store task ID, title, description, due date, and completion status. Validate required task information. Provide accessor and mutator methods. Provide a readable string version of the task. |
| Collaborators | `TaskManager`, `TaskFileStorage`, `TaskTableModel`, `TaskDialog` |

## 5. CRC Card: TaskManager

| Class | TaskManager |
|---|---|
| Responsibilities | Maintain the list of tasks. Create tasks with unique IDs. Update task information. Mark tasks complete or incomplete. Delete tasks. Return all tasks, completed tasks, or pending tasks. |
| Collaborators | `Task`, `TaskFileStorage`, `MainFrame` |

## 6. CRC Card: TaskFileStorage

| Class | TaskFileStorage |
|---|---|
| Responsibilities | Load tasks from a text file. Save tasks to a text file. Escape special text characters so task data stays readable and safe. Skip invalid saved lines. |
| Collaborators | `Task`, `TaskManager`, `MainFrame` |

## 7. Individual UML Class Diagrams

### Task

| UML Section | Details |
|---|---|
| Attributes | `- id: int`<br>`- title: String`<br>`- description: String`<br>`- dueDate: LocalDate`<br>`- completed: boolean` |
| Methods | `+ Task(id, title, description, dueDate, completed)`<br>`+ getId(): int`<br>`+ setId(id): void`<br>`+ getTitle(): String`<br>`+ setTitle(title): void`<br>`+ getDescription(): String`<br>`+ setDescription(description): void`<br>`+ getDueDate(): LocalDate`<br>`+ setDueDate(dueDate): void`<br>`+ isCompleted(): boolean`<br>`+ setCompleted(completed): void`<br>`+ getDueDateText(): String`<br>`+ parseDateOrNull(text): LocalDate`<br>`+ equals(obj): boolean`<br>`+ hashCode(): int`<br>`+ toString(): String` |
| Description / Business Rules | Task ID must be positive. Title is required. Due date must be blank or in `yyyy-MM-dd` format. |

### TaskManager

| UML Section | Details |
|---|---|
| Attributes | `- tasks: List<Task>`<br>`- nextId: int` |
| Methods | `+ TaskManager()`<br>`+ replaceAll(loadedTasks): void`<br>`+ createTask(title, description, dueDate): Task`<br>`+ updateTask(task, title, description, dueDate): void`<br>`+ markCompleted(task, completed): void`<br>`+ deleteTask(task): boolean`<br>`+ getAllTasks(): List<Task>`<br>`+ getCompletedTasks(): List<Task>`<br>`+ getPendingTasks(): List<Task>`<br>` + findById(id): Optional<Task>` |
| Description / Business Rules | New tasks receive unique IDs. The completed-task view only contains tasks where `completed` is true. The pending-task view contains tasks where `completed` is false. |


### TaskFileStorage

| UML Section | Details |
|---|---|
| Attributes | `- filePath: Path` |
| Methods | `+ TaskFileStorage(filePath)`<br>`+ loadTasks(): List<Task>`<br>`+ saveTasks(tasks): void`<br>`- escape(text): String`<br>`- unescape(text): String` |
| Description / Business Rules | Data is stored in a text file. Invalid saved lines are ignored to avoid crashing the application. |

### TaskTableModel

| UML Section | Details |
|---|---|
| Attributes | `- columns: String[]`<br>`- tasks: List<Task>` |
| Methods | `+ setTasks(tasks): void`<br>`+ getTaskAt(rowIndex): Task`<br>`+ getRowCount(): int`<br>`+ getColumnCount(): int`<br>`+ getColumnName(column): String`<br>`+ getColumnClass(columnIndex): Class<?>`<br>`+ getValueAt(rowIndex, columnIndex): Object` |
| Description / Business Rules | Table rows must represent the selected filter (all, completed, or pending tasks). |

### TaskDialog

| UML Section | Details |
|---|---|
| Attributes | `- titleField: JTextField`<br>`- descriptionArea: JTextArea`<br>`- dueDateField: JTextField`<br>`- confirmed: boolean` |
| Methods | `+ TaskDialog(owner, dialogTitle, existingTask)`<br>`- buildLayout(): void`<br>`- onSave(): void`<br>`- validateInput(): void`<br>`+ isConfirmed(): boolean`<br>`+ getTaskTitle(): String`<br>`+ getTaskDescription(): String`<br>`+ getDueDateText(): String`<br>`+ getDueDate(): LocalDate` |
| Description / Business Rules | A task cannot be saved without a title. Due date format must be valid. |

### MainFrame

| UML Section | Details |
|---|---|
| Attributes | `- taskManager: TaskManager`<br>`- storage: TaskFileStorage`<br>`- tableModel: TaskTableModel`<br>`- taskTable: JTable`<br>`- filterComboBox: JComboBox<String>`<br>`- statusLabel: JLabel` |
| Methods | `+ MainFrame()`<br>`- buildLayout(): void`<br>`- loadTasksFromFile(): void`<br>`- saveTasksToFile(): void`<br>`- addTask(): void`<br>`- editTask(): void`<br>`- toggleCompleted(): void`<br>`- deleteTask(): void`<br>`- getSelectedTask(): Task`<br>`- refreshTable(): void`<br>`- showError(message): void` |
| Description / Business Rules | Changes are saved after add, edit, complete, and delete actions. |

### App

| UML Section | Details |
|---|---|
| Attributes | None |
| Methods | `+ main(args): void` |
| Description / Business Rules | Starts the GUI on the Swing event dispatch thread. |

## 8. Class Relationship Diagram

| Class A | Relationship | Class B |
|---|---|---|
| `App` | creates/starts | `MainFrame` |
| `MainFrame` | uses | `TaskManager` |
| `MainFrame` | uses | `TaskFileStorage` |
| `MainFrame` | uses | `TaskTableModel` |
| `MainFrame` | opens | `TaskDialog` |
| `TaskManager` | contains many | `Task` |
| `TaskFileStorage` | loads/saves many | `Task` |
| `TaskTableModel` | displays many | `Task` |
| `TaskDialog` | reads/updates data for | `Task` |

Text version of the relationship diagram:

```text
App
 |
 v
MainFrame ---- uses ---- TaskManager ---- contains many ---- Task
   |                 |                                      ^
   |                 +---- saves/loads through ---- TaskFileStorage
   |
   +---- uses ---- TaskTableModel ---- displays many ---- Task
   |
   +---- opens ---- TaskDialog ---- edits task fields ---- Task
```

## 9. Data Storage Format

The application stores tasks in `data/tasks.txt`. Each line represents one task with fields separated by tab characters:

```text
id    title    description    dueDate    completed
```

Example:

```text
1    Finish CS 3354 project    Complete implementation and design document.    2026-05-04    false
```

