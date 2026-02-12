package com.tasktracker.storage;

import java.util.List;
import java.util.ArrayList;

public class TaskStorage {



    public List<String> getTasks() {
        return tasks;
    }

    public void addTask(String task) {
        tasks.add(task);
    }
}