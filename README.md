# Java Swing ToDo List Application

A lightweight, desktop task management application built with Java Swing and Gradle. Features persistent file storage, task status tracking, and a clean desktop GUI interface.

---

## Features

- **Task Management:** Create, edit, complete, and delete tasks.
- **Filtered Views:** Switch between displaying all tasks or filtering for completed tasks.
- **Data Persistence:** Automatically saves and loads your tasks to/from plain text storage (`data/tasks.txt`).
- **Clean Architecture:** Uses Java Collections (`ArrayList`, `List`) for efficient state management in memory.

---

## Technologies Used

- **Language:** Java 21
- **GUI Framework:** Java Swing
- **Build System:** Gradle
- **Storage:** File I/O (`java.io`)

---

## Getting Started

### Prerequisites

- **Java Development Kit (JDK) 21** or higher installed.
- **Gradle** (or use the included Gradle wrapper).

### Build & Run

From the root folder of the project, run:

```bash
# On Mac/Linux
./gradlew run

# On Windows (Command Prompt)
gradlew run