package user.todolist.service;

import user.todolist.entity.Task;
import user.todolist.entity.User;
import user.todolist.repository.TaskRepository;
import user.todolist.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repo;
    private final UserRepository userRepo;

    public TaskService(TaskRepository repo, UserRepository userRepo) {
        this.repo = repo;
        this.userRepo = userRepo;
    }

    public List<Task> getAllTasks() {
        return repo.findAll();
    }

    public Task getTask(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
    }

    public Task createTask(Task task, String username) {
        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        task.setUser(user);
        return repo.save(task);
    }

    public Task updateTask(Long id, Task updated, String username) {
        Task task = getTask(id);

        // Owner check
        if (!task.getUser().getUsername().equals(username)) {
            throw new RuntimeException("You can only update your own tasks");
        }

        task.setTitle(updated.getTitle());
        task.setDescription(updated.getDescription());
        task.setStatus(updated.getStatus());
        task.setDueDate(updated.getDueDate());

        return repo.save(task);
    }

    public void deleteTask(Long id, String username) {
        Task task = getTask(id);

        // Owner check
        if (!task.getUser().getUsername().equals(username)) {
            throw new RuntimeException("You can only delete your own tasks");
        }

        repo.deleteById(id);
    }

    public List<Task> getMyTasks(String username) {
        return repo.findByUserUsername(username);
    }
}