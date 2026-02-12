package com.tasktracker.storage;

import java.util.*;
import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import com.tasktracker.model.Task;

public class TaskStorage {

    private final Path filePath = Paths.get("tasks.json");

    public TaskStorage() {
        try {
            if (!Files.exists(filePath)) {
                Files.createFile(filePath);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public List<Task> read() {
        try {
            String json = Files.readString(filePath);
            if (json == null || json.isEmpty() || json.equals("[]")) {
                return new ArrayList<>();
            }

            List<Task> tasks = new ArrayList<>();

            json = json.substring(1, json.length() - 1).trim();
            if (json.isEmpty()) return tasks;

            String[] items = json.split("},");
            for (String item : items) {
                if (!item.endsWith("}")) item += "}";
                tasks.add(parse(item));
            }
            return tasks;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public Task parse(String json) {
        Task t = new Task();
        json = json.replaceAll("[{}\"]", "");
        String[] fields = json.split(",");

        for (String field : fields) {
            String[] kv = field.split(":",2);

            if (kv.length < 2) continue;

            String key = kv[0].trim();
            String value = kv[1].trim();

            switch (key) {
                case "id" : t.setId(Integer.parseInt(value)); break;
                case "description" : t.setDescription(value); break;
                case "status" : t.setStatus(value); break;
                case "createdAt" : t.setCreatedAt(LocalDateTime.parse(value)); break;
                case "updatedAt" : t.setUpdatedAt(LocalDateTime.parse(value)); break;
            }
        }

        return t;
    }

    public void write(List<Task> tasks) {
        StringBuilder sb = new StringBuilder("[\n");

        for (int i = 0; i < tasks.size(); i++) {
            Task t = tasks.get(i);

            sb.append(" {")
            .append(String.format("\"id\":\"%s\",",t.getId()))
            .append(String.format("\"description\":\"%s\",",t.getDescription()))
            .append(String.format("\"status\":\"%s\",",t.getStatus()))
            .append(String.format("\"createdAt\":\"%s\",",t.getCreatedAt()))
            .append(String.format("\"updatedAt\":\"%s\"",t.getUpdatedAt()))
            .append("}");

            if (i < tasks.size() - 1) sb.append(",");
            sb.append("\n");
        }

        sb.append("]");

        try {
            Files.writeString(filePath, sb.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}