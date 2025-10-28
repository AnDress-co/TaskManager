package Project.TaskManager.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import Project.TaskManager.model.Task;

public interface TaskRepository extends JpaRepository<Task, Integer> {
    List<Task> findByUserId(int userId);
}
