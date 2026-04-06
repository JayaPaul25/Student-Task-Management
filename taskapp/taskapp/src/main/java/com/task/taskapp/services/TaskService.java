package com.task.taskapp.services;

import com.task.taskapp.models.Tasks;
import com.task.taskapp.repository.TaskRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Tasks> getAllTasks() {
return taskRepository.findAll();
    }


    public void createTasks(String title) {
        Tasks tasks = new Tasks();
        tasks.setTitle(title);
        tasks.setCompleted(false);
        taskRepository.save(tasks);
    }

    public void deleteTasks(Long id) {
        taskRepository.deleteById(id);
    }

    public void toggleTasks(Long id) {
        Tasks tasks = taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid task id"));
                tasks.setCompleted(!tasks.isCompleted());
                taskRepository.save(tasks);
    }
}
