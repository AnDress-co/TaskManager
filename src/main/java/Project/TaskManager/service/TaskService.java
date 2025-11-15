package Project.TaskManager.service;

import Project.TaskManager.repository.TaskRepository;
import Project.TaskManager.model.Task;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    public TaskService (TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTask() {
        return this.taskRepository.findAll();
    }

    public List<Task> getTasksByUserId(int userId) {
        return this.taskRepository.findByUserId(userId);
    }

    public Task saveTask(Task task) {
        return this.taskRepository.save(task);
    }

    public Task updateTask(int id, Task updatedTask) {
        Task existingTask = taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Tarea no encontrada"));

        existingTask.setTitle(updatedTask.getTitle());
        existingTask.setDescription(updatedTask.getDescription());        
        
        return taskRepository.save(existingTask);
    }

    public void deleteTask(int idTask) {
        this.taskRepository.deleteById(idTask);
    }
}
