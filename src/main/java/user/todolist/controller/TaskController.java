package user.todolist.controller;

import org.springframework.security.core.Authentication;
import user.todolist.entity.Task;
import user.todolist.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import org.springframework.security.core.Authentication;
import user.todolist.entity.Task;
import user.todolist.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home() {
        return "App Running";
    }

    @GetMapping
    public List<Task> getMyTasks(Authentication auth) {
        return service.getMyTasks(auth.getName());
    }

    @GetMapping("/{id}")
    public Task getTask(@PathVariable Long id) {
        return service.getTask(id);
    }

    @PostMapping
    public Task createTask(@RequestBody Task task, Authentication auth) {
        return service.createTask(task, auth.getName());
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task task, Authentication auth) {
        return service.updateTask(id, task, auth.getName());
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id, Authentication auth) {
        service.deleteTask(id, auth.getName());
    }
}