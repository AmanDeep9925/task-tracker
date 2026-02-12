package com.tasktracker.services;

import com.tasktracker.storage.TaskStorage;
import com.tasktracker.model.Task;

import java.time.LocalDateTime;
import java.util.*;

public class TaskService {

    public TaskStorage storage = new TaskStorage();

    private List<Task> tasks() {
        return storage.read();
    }

    private void save(List<Task> list) {
        storage.write(list);
    }

    public void addTask(String description) {
        List<Task> list = tasks();
        int id = list.stream().map(t -> t.getId()).max(Integer::compare).orElse(0) + 1;

        Task t = new Task(id,description);
        list.add(t);
        save(list);
        System.out.println("Task added successfully (ID: " + id + ")");

    }

    public void update(int id, String desc) {
        List<Task> list = tasks();

        for (Task t : list) {
            if (t.getId() == id) {
                t.setDescription(desc);
                t.setUpdatedAt(LocalDateTime.now());
                save(list);
                System.out.println("Task updated");
                return;
            }
        }
        System.out.println("Task not found");
    }

    public void delete(int id) {
        List<Task> list = tasks();
        boolean removed = list.removeIf(t -> t.getId() == id);

        if (!removed) {
            System.out.println("Task not found");
            return;
        }

        save(list);
        System.out.println("Task deleted");
    }

    public void mark(int id, String status) {
        List<Task> list = tasks();

        for (Task t : list) {
            if (t.getId() == id) {
                t.setStatus(status);
                t.setUpdatedAt(LocalDateTime.now());
                save(list);
                System.out.println("Task updated");
                return;
            }
        }
        System.out.println("Task not found");
    }

    public void list(String filter) {
        List<Task> list = tasks();
        for (Task t : list) {
            if (filter == null || t.getStatus().equals(filter))
                System.out.printf("%d | %s | %s%n", t.getId(), t.getStatus(), t.getDescription());
        }
    }
}