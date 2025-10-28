package Project.TaskManager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import Project.TaskManager.model.User;

public interface UserRepository extends JpaRepository<User, Integer> {}
