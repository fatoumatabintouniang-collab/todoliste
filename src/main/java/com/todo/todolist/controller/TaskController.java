package com.todo.todolist.controller;

import com.todo.todolist.model.Task;
import com.todo.todolist.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @GetMapping
    public String listTasks(
            @RequestParam(required = false, defaultValue = "") String search,
            @RequestParam(required = false, defaultValue = "all") String filter,
            Model model) {

        List<Task> tasks = service.getAllTasks();

        // Filtre par statut
        if (!filter.equals("all")) {
            tasks = tasks.stream()
                    .filter(t -> t.getStatus().equalsIgnoreCase(filter))
                    .collect(Collectors.toList());
        }

        // Filtre par recherche (titre)
        if (!search.isEmpty()) {
            String q = search.toLowerCase();
            tasks = tasks.stream()
                    .filter(t -> t.getTitle().toLowerCase().contains(q))
                    .collect(Collectors.toList());
        }

        // Stats sur TOUTES les tâches (pas filtrées)
        List<Task> allTasks = service.getAllTasks();
        long totalCount = allTasks.size();
        long coursCount = allTasks.stream().filter(t -> "EN COURS".equals(t.getStatus())).count();
        long termineCount = allTasks.stream().filter(t -> "TERMINE".equals(t.getStatus())).count();

        model.addAttribute("tasks", tasks);
        model.addAttribute("search", search);
        model.addAttribute("filter", filter);
        model.addAttribute("totalCount", totalCount);
        model.addAttribute("coursCount", coursCount);
        model.addAttribute("termineCount", termineCount);

        return "tasks";
    }

    @GetMapping("/complete/{id}")
    public String completeTask(@PathVariable Long id) {
        Task task = service.getAllTasks().stream()
                .filter(t -> t.getId().equals(id))
                .findFirst().orElse(null);
        if (task != null) {
            task.setStatus("TERMINE");
            service.saveTask(task);
        }
        return "redirect:/tasks";
    }

    @GetMapping("/toggleStatus/{id}")
    public String toggleStatus(@PathVariable Long id) {
        Task task = service.getAllTasks().stream()
                .filter(t -> t.getId().equals(id))
                .findFirst().orElse(null);
        if (task != null) {
            task.setStatus("EN COURS".equals(task.getStatus()) ? "TERMINE" : "EN COURS");
            service.saveTask(task);
        }
        return "redirect:/tasks";
    }

    @PostMapping("/add")
    public String addTask(Task task) {
        task.setStatus("EN COURS");
        service.saveTask(task);
        return "redirect:/tasks";
    }

    @GetMapping("/edit/{id}")
    public String editTaskForm(@PathVariable Long id, Model model) {
        Task task = service.getAllTasks().stream()
                .filter(t -> t.getId().equals(id))
                .findFirst().orElse(null);
        if (task == null) return "redirect:/tasks";
        model.addAttribute("task", task);
        return "edit-task";
    }

    @PostMapping("/update/{id}")
    public String updateTask(@PathVariable Long id, @ModelAttribute Task updatedTask) {
        Task task = service.getAllTasks().stream()
                .filter(t -> t.getId().equals(id))
                .findFirst().orElse(null);
        if (task != null) {
            task.setTitle(updatedTask.getTitle());
            task.setDescription(updatedTask.getDescription());
            task.setStatus(updatedTask.getStatus());
            service.saveTask(task);
        }
        return "redirect:/tasks";
    }

    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id) {
        service.deleteTask(id);
        return "redirect:/tasks";
    }
}