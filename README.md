# 📋 Student Task Management System

A simple console-based **Student Task Management System** built in Java. This was created as a midterm project and demonstrates core OOP principles alongside fundamental data structure operations such as insertion, search, deletion, and sorting.

---

## ✨ Features

| # | Feature | Description |
|---|---|---|
| 1 | **Add Task** | Add a new task with a unique ID, name, and priority level |
| 2 | **View Tasks** | Display all tasks in a formatted table |
| 3 | **Search Task** | Look up a specific task by its ID |
| 4 | **Delete Task** | Remove a task from the list by ID |
| 5 | **Sort Tasks** | Sort all tasks by Task ID in ascending order (Insertion Sort) |
| 6 | **Exit** | Quit the application |

---

## 🖥️ Sample Output

```
========== STUDENT TASK MANAGEMENT SYSTEM ==========
1. Add Task
2. View Tasks
3. Search Task
4. Delete Task
5. Sort Tasks
6. Exit
Enter your choice:

======== Task List ========
ID    | Task Name            | Priority
------+----------------------+-----------
1     | Data Structures HW   | High
2     | OOP Lab Report       | Medium
3     | Math Assignment      | Low
```

---

## 🛠️ Tech Stack

- **Language:** Java
- **IDE:** IntelliJ IDEA
- **Storage:** In-memory (`ArrayList<Student>`)
- **Input:** `Scanner` (console)

---

## 📁 Project Structure

```
Midterm/
└── src/
    └── StudentTaskMS/
        ├── Main.java       # Entry point — main loop and menu dispatch
        ├── Menu.java       # All menu operations (add, view, search, delete, sort)
        └── Student.java    # Student/Task model (taskID, taskName, priorLevel)
```

### Class Responsibilities

**`Main.java`** — Runs the main `do-while` loop, reads the user's menu choice, and dispatches to the appropriate method in `Menu`.

**`Menu.java`** — Contains all business logic. Manages a static `ArrayList<Student>` as the in-memory task store. Implements duplicate ID checking on add, linear search by ID, and insertion sort by Task ID.

**`Student.java`** — A plain Java class (POJO) representing a task record with three fields: `taskID` (int), `taskName` (String), and `priorLevel` (String), with standard getters and setters.

---

## 🚀 Getting Started

### Prerequisites

- JDK 8 or higher
- IntelliJ IDEA (recommended) or any Java IDE

### Run in IntelliJ IDEA

1. Clone the repository:
   ```bash
   git clone https://github.com/Trovz/Midterm.git
   ```
2. Open the project folder in IntelliJ IDEA.
3. Navigate to `src/StudentTaskMS/Main.java`.
4. Click the **▶ Run** button or press `Shift + F10`.

### Run via Command Line

```bash
cd Midterm/src
javac StudentTaskMS/*.java
java StudentTaskMS.Main
```

---

## 📌 Usage Guide

1. **Add a task** — Enter a unique Task ID (integer), a task name, and a priority level (`High`, `Medium`, or `Low`). Duplicate IDs are rejected.
2. **View tasks** — Prints all tasks in a formatted three-column table.
3. **Search a task** — Enter a Task ID; the matching task is displayed or a not-found message is shown.
4. **Delete a task** — Enter a Task ID to remove it permanently from the list.
5. **Sort tasks** — Sorts the in-memory list by Task ID (ascending) using insertion sort and displays the updated list.

> ⚠️ Data is stored in memory only. All tasks are lost when the application exits.

---

## 🔑 Key Concepts Demonstrated

- Object-Oriented Programming (encapsulation via getters/setters)
- `ArrayList` for dynamic collection management
- Linear search for lookup and deletion
- Insertion sort algorithm
- Console I/O with `Scanner`
- Input validation (duplicate ID check)
