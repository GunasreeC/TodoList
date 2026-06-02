package com.app.todo.Controller;

import org.springframework.ui.Model;
import com.app.todo.Service.TaskService;
import com.app.todo.model.Task;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class TaskController {

    public final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public String getTasks(Model model){
        List<Task> tasks= taskService.getAllTasks();
        model.addAttribute("tasks",tasks);
        return "tasks";
    }
}
