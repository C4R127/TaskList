package com.example.TaskList.repository;

import com.example.TaskList.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    // ¡Listo! No necesitas escribir nada más.
    // Al extender de JpaRepository, ya tienes métodos como:
    // .save()   -> Guardar
    // .findAll() -> Buscar todo
    // .delete()  -> Borrar
    // .findById() -> Buscar por ID
}