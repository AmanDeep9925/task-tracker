package com.tasktracker;

import com.tasktracker.services.TaskService;
import com.tasktracker.enums.Commands;

public class TaskTracker {

    private static TaskService taskService = new TaskService();

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("No command is selected");
        }

        Commands command = Commands.valueOf(args[0]);

        switch (command) {
            case ADD -> taskService.addTask(args);
            case UPDATE -> System.out.println("Updated task");
            case DELETE -> System.out.println("Deleted task");
            case LIST -> taskService.listTasks();
        }

    }
}