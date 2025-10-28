package Project.TaskManager.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import Project.TaskManager.model.Task;
import Project.TaskManager.service.TaskService;
import Project.TaskManager.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
@RequestMapping("/tasks")
public class TaskController {
    private final UserService userService;
    private final TaskService taskService;

    public TaskController(UserService userService, TaskService taskService) {
        this.userService = userService;
        this.taskService = taskService;
    }

    @GetMapping
    public String listTasks(Model model) {
        model.addAttribute("tasks", taskService.getAllTask());
        model.addAttribute("task", new Task());
        model.addAttribute("users", userService.getAllUsers());
        return "tasks";
    }
    
    @PostMapping("/add")
    public String addTask(@ModelAttribute Task task) {
        taskService.savaTask(task);
        return "redirect:/tasks";
    }

    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable int id) {
        taskService.deleteTask(id);
        return "redirect:/tasks";
    }
}
