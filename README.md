
# Task Tracker

A simple console-based task management application built using Java.

Task Tracker allows users to create, view, update, complete, delete, and filter tasks. It also saves tasks locally so that data remains available after restarting the application.

## Features

- Add new tasks
- View all tasks
- Mark tasks as completed
- Delete tasks
- Filter tasks by status (Pending / Completed)
- Edit task descriptions
- Automatically save tasks to a local file
- Load previously saved tasks when the application starts
- Input validation for invalid entries

## Technologies Used

- Java
- Object Serialization
- Git
- GitHub

## Project Structure

TaskTracker/
│
├── Main.java
├── Task.java
├── TaskManager.java
├── TaskStorage.java
├── Status.java
├── tasks.dat
└── README.md

Note: tasks.dat is generated automatically when tasks are saved. It is excluded from Git.

## Prerequisites

- Java JDK 21 or later
- Git (optional, for cloning the repository)

Check your Java installation:

    java -version

## Getting Started

### 1. Clone the repository

    git clone https://github.com/Hash-156/TaskTracker.git

### 2. Navigate to the project directory

    cd TaskTracker

### 3. Compile the application

    javac *.java

### 4. Run the application

    java Main

## Usage

When the application starts, the following menu is displayed:

    ===== TASK TRACKER =====
    1. Add Task
    2. View All Tasks
    3. Mark Task as Completed
    4. Delete Task
    5. Filter Tasks by Status
    6. Edit Task Description
    7. Exit

Enter the corresponding number to perform an operation.

### Example

    Enter task description: Learn Java
    Task added successfully.

    Enter task description: Practice SQL
    Task added successfully.

Tasks can then be viewed, edited, completed, deleted, or filtered by status.

## Data Persistence

Task Tracker uses Java Object Serialization to store task information in a local file named `tasks.dat`.

- Tasks are saved when they are added, edited, completed, or deleted.
- Previously saved tasks are loaded automatically when the application starts.
- Task IDs continue from the previous sequence.

The `tasks.dat` file is generated locally and is not included in the GitHub repository.

## Future Improvements

This project is intentionally kept simple. Additional improvements may be considered in the future.

## Author

Mohammed Farhan I

GitHub: https://github.com/Hash-156
