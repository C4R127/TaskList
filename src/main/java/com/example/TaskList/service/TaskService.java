package com.example.TaskList.service;

import com.example.TaskList.model.Task;
import com.example.TaskList.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    // Inyectamos el repositorio (el almacenero) para poder usarlo
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // 1. Obtener todas las tareas
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // 2. Guardar una tarea nueva
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    // 3. Borrar una tarea por su ID
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    // 4. Obtener una tarea por ID (útil para editar)
    public Task getTaskById(Long id) {
        return taskRepository.findById(id).orElse(null);
    }
}