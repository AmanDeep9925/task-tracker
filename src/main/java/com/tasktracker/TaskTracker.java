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
            case ADD -> taskService.addTask(args[1]);
            case UPDATE -> taskService.update(
                    Integer.parseInt(args[1]), args[2]);
            case DELETE -> taskService.delete(
                    Integer.parseInt(args[1]));
            case MARK_IN_PROGRESS -> taskService.mark(
                    Integer.parseInt(args[1]), "in-progress");
            case MARK_DONE -> taskService.mark(
                    Integer.parseInt(args[1]), "done");
            case LIST -> {
                if (args.length == 1)
                    taskService.list(null);
                else
                    taskService.list(args[1]);
            }
            default -> System.out.println("Unknown command");
        }

    }
}