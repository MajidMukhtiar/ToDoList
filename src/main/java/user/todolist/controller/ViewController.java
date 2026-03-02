package user.todolist.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import user.todolist.service.TaskService;
import user.todolist.entity.Task;

import java.security.Principal;
import java.util.List;

@Controller
public class ViewController {

    private final TaskService taskService;

    public ViewController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/login-page")
    public String loginPage() {
        return "login"; // login.html
    }

    @GetMapping("/tasks-page")
    public String tasksPage(Model model, Principal principal) {
        List<Task> tasks;

        // check if user is logged in
        if (principal != null) {
            String username = principal.getName();
            tasks = taskService.getMyTasks(username);
        } else {
            tasks = List.of(); // empty list if not logged in
        }

        model.addAttribute("tasks", tasks);
        return "tasks"; // tasks.html
    }
}