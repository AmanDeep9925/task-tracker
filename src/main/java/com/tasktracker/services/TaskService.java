package com.tasktracker.services;

import com.tasktracker.storage.TaskStorage;
import com.tasktracker.model.Task;

public class TaskService {

    public TaskStorage taskStorage = new TaskStorage();

    public void addTask(String[] args) {
        String taskDescription = args[1];
        int tasks = taskStorage.getTasks().size();
        Task task = new Task(tasks - 1,taskDescription);
        taskStorage.addTask(task.toString());
    }

    public void listTasks() {
        for (String task : taskStorage.getTasks()) {
            System.out.println(task);
        }
    }
}