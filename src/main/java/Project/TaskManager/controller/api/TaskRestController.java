package Project.TaskManager.controller.api;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Project.TaskManager.model.Task;
import Project.TaskManager.service.TaskService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;





@RestController
@RequestMapping("/api/tasks")
public class TaskRestController {

    final TaskService taskService;

    TaskRestController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public List<Task> listTask() {
        return taskService.getAllTask();
    }
    
    @PostMapping
    public Task saveTask(@RequestBody Task task) {                
        return taskService.saveTask(task);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable int id, @RequestBody Task task) {
        return taskService.saveTask(task);                        
    }
    
    @GetMapping("/{id}")
    public void deleteTask(@RequestParam int id) {
        taskService.deleteTask(id);
    }
    
}
