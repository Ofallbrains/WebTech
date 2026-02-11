package com.example.question5_taskmanagemet_api.controller;

import com.example.question5_taskmanagemet_api.model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private List<Task> tasks = new ArrayList<>();

    // Sample data
    public TaskController() {
        tasks.add(new Task(1L, "Study Spring Boot",
                "Learn REST APIs", false, "HIGH", "2026-02-15"));

        tasks.add(new Task(2L, "Buy groceries",
                "Milk, Bread, Eggs", true, "MEDIUM", "2026-02-11"));

        tasks.add(new Task(3L, "Workout",
                "Gym session", false, "LOW", "2026-02-12"));
    }

    // GET all tasks
    @GetMapping
    public List<Task> getAllTasks() {
        return tasks;
    }

    // GET task by ID
    @GetMapping("/{taskId}")
    public Task getTaskById(@PathVariable Long taskId) {
        return tasks.stream()
                .filter(t -> t.getTaskId().equals(taskId))
                .findFirst()
                .orElse(null);
    }

    // GET by completion status
    @GetMapping("/status")
    public List<Task> getByStatus(@RequestParam boolean completed) {
        return tasks.stream()
                .filter(t -> t.isCompleted() == completed)
                .collect(Collectors.toList());
    }

    // GET by priority
    @GetMapping("/priority/{priority}")
    public List<Task> getByPriority(@PathVariable String priority) {
        return tasks.stream()
                .filter(t -> t.getPriority().equalsIgnoreCase(priority))
                .collect(Collectors.toList());
    }

    // POST create task
    @PostMapping
    public Task createTask(@RequestBody Task task) {
        tasks.add(task);
        return task;
    }

    // PUT update task
    @PutMapping("/{taskId}")
    public Task updateTask(@PathVariable Long taskId,
                           @RequestBody Task updatedTask) {

        for (Task task : tasks) {
            if (task.getTaskId().equals(taskId)) {
                task.setTitle(updatedTask.getTitle());
                task.setDescription(updatedTask.getDescription());
                task.setCompleted(updatedTask.isCompleted());
                task.setPriority(updatedTask.getPriority());
                task.setDueDate(updatedTask.getDueDate());
                return task;
            }
        }
        return null;
    }

    // PATCH mark task as completed
    @PatchMapping("/{taskId}/complete")
    public Task markCompleted(@PathVariable Long taskId) {

        for (Task task : tasks) {
            if (task.getTaskId().equals(taskId)) {
                task.setCompleted(true);
                return task;
            }
        }
        return null;
    }

    // DELETE task
    @DeleteMapping("/{taskId}")
    public String deleteTask(@PathVariable Long taskId) {
        tasks.removeIf(task -> task.getTaskId().equals(taskId));
        return "Task deleted successfully";
    }
}

