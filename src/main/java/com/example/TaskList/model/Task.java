package com.example.TaskList.model;

import jakarta.persistence.*;

@Entity // 1. Esto le dice a Spring: "Crea una tabla en la BD para esta clase"
@Table(name = "tasks") // 2. La tabla se llamará "tasks"
public class Task {

    @Id // 3. Esta es la llave primaria (ID)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 4. El ID se autoincrementa (1, 2, 3...)
    private Long id;

    private String title;

    private String description;

    private boolean completed;

    // --- CONSTRUCTORES ---
    public Task() {
    }

    public Task(String title, String description, boolean completed) {
        this.title = title;
        this.description = description;
        this.completed = completed;
    }

    // --- GETTERS Y SETTERS (Necesarios para que Spring lea y escriba datos) ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}