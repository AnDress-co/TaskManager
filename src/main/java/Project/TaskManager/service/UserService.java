
package Project.TaskManager.service;

import Project.TaskManager.repository.UserRepository;
import Project.TaskManager.model.User;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public User updateUser(int id, User updatedUser) {
        User existingUser = userRepository.findById(id).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        existingUser.setName(updatedUser.getName());
        existingUser.setLastName(updatedUser.getLastName());
        existingUser.setPosition(updatedUser.getPosition());
        existingUser.setEmail(updatedUser.getEmail());

        return userRepository.save(existingUser);
    }


    public void findUserById(int userId) {
        userRepository.findById(userId);
    }    

    public void deleteUser(int userId) {
        userRepository.deleteById(userId);        
    }
}
