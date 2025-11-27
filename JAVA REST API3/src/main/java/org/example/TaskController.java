package org.example;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final List<Task> tasks = new ArrayList<>();
    private Long nextId = 1L;

    @PostMapping
    public Task createTask(@RequestBody String title) {
        Task newTask = new Task(nextId++, title, false);
        tasks.add(newTask);
        return newTask;
    }

    @GetMapping
    public List<Task> getAllTasks() {
        return tasks;
    }

    private Task findTaskById(Long id) {
        return tasks.stream().filter(t -> t.getId().equals(id)).findFirst().orElse(null);
    }

    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id) {
        return findTaskById(id);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task updatedTask) {
        Task existingTask = findTaskById(id);
        if (existingTask != null) {
            existingTask.setTitle(updatedTask.getTitle());
            existingTask.setCompleted(updatedTask.isCompleted());
            return existingTask;
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        tasks.removeIf(t -> t.getId().equals(id));
    }
}