package com.example.TaskList.controller;

import com.example.TaskList.model.Task;
import com.example.TaskList.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:5173") // Permite que React se conecte
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    // 1. OBTENER TODAS LAS TAREAS (GET)
    @GetMapping
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // 2. CREAR UNA TAREA (POST)
    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskRepository.save(task);
    }

    // 3. ACTUALIZAR UNA TAREA (PUT) -> Este es el nuevo que te daba error
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task taskDetails) {
        Task task = taskRepository.findById(id).orElseThrow();
        task.setCompleted(taskDetails.isCompleted()); // Actualizamos el estado
        return taskRepository.save(task);
    }

    // 4. BORRAR UNA TAREA (DELETE)
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskRepository.deleteById(id);
    }
}