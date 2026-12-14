# To-Do List App

![Java](https://img.shields.io/badge/Java-17+-ED8B00?logo=openjdk&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0+-4479A1?logo=mysql&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-green)

A desktop task manager written in Java. It has a **Swing GUI** and a **console mode**, and stores tasks in a **MySQL** database through JDBC.

## Features

- Add tasks with a title, category and due date
- List all tasks or filter them by category
- Mark tasks as completed
- Delete tasks
- Tasks persist in MySQL between sessions

## Tech stack

| Layer | Technology |
|-------|------------|
| Language | Java 17 |
| GUI | Java Swing |
| Persistence | MySQL 8 via JDBC (MySQL Connector/J) |

## Getting started

### 1. Create the database

```sql
CREATE DATABASE todo_list_app;
USE todo_list_app;

CREATE TABLE tasks (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    category VARCHAR(100),
    due_date DATE,
    completed BOOLEAN DEFAULT FALSE
);
```

### 2. Get the JDBC driver

Download [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/) (platform independent) and place the `.jar` in a `lib/` folder:

```
lib/mysql-connector-j-9.1.0.jar
```

### 3. Configure the connection

Credentials are read from environment variables (nothing is hard-coded):

| Variable | Default |
|----------|---------|
| `DB_URL` | `jdbc:mysql://localhost:3306/todo_list_app` |
| `DB_USER` | `root` |
| `DB_PASSWORD` | *(empty)* |

```powershell
# PowerShell
$env:DB_USER = "root"
$env:DB_PASSWORD = "your-password"
```

```bash
# bash
export DB_USER=root
export DB_PASSWORD=your-password
```

### 4. Build and run

```bash
git clone https://github.com/kselionis/To-Do-List-App.git
cd To-Do-List-App
javac -d out -cp lib/mysql-connector-j-9.1.0.jar *.java
```

Run the GUI:

```bash
java -cp "out;lib/mysql-connector-j-9.1.0.jar" ToDoListAppUI   # Windows
java -cp "out:lib/mysql-connector-j-9.1.0.jar" ToDoListAppUI   # macOS / Linux
```

Or the console version: replace `ToDoListAppUI` with `Main`.

## Project structure

| File | Responsibility |
|------|----------------|
| `DatabaseConnection.java` | Opens JDBC connections using the environment configuration |
| `Task.java` | Task model (`id`, `title`, `category`, `dueDate`, `completed`) |
| `TaskManager.java` | Data access: add, list, complete and delete tasks |
| `ToDoListAppUI.java` | Swing GUI entry point |
| `Main.java` | Console menu entry point |

## Roadmap

- [ ] User accounts with personal task lists
- [ ] Export tasks to CSV
- [ ] Recurring tasks
- [ ] Migrate the UI to JavaFX

## License

Released under the [MIT License](LICENSE).
