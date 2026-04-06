package com.task.taskapp.controller;

import com.task.taskapp.models.Tasks;
import com.task.taskapp.services.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
//@RequestMapping("/task")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }
    @GetMapping
    public String getTasks(Model model) {
        List<Tasks> task = taskService.getAllTasks();
        model.addAttribute("task", task);
        return "task";
    }
        @PostMapping
        public String createTasks(@RequestParam String title){
        taskService.createTasks(title);

        return "redirect:/";
    }
    @GetMapping("/{id}/delete")
    public String deleteTasks(@PathVariable Long id) {
        taskService.deleteTasks(id);
        return "redirect:/";
    }
    @GetMapping("/{id}/toggle")
    public String toggleTasks(@PathVariable Long id) {
        taskService.toggleTasks(id);
        return "redirect:/";
    }
}
