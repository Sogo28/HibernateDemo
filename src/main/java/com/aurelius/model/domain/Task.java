package com.aurelius.model.domain;

import jakarta.persistence.*;

@Entity
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int  id;
    private String description;

    public enum TaskStatus{
        ACTIVE,
        DONE
    }
    @Enumerated(EnumType.STRING)
    private TaskStatus status;


    // Constructor(s)
    public Task(){
        this.status = TaskStatus.ACTIVE;
    }

    public Task(String description) {
        this();
        this.description = description;
    }

    public Task(int id, String description) {
        this(description);
        this.id = id;
    }


    // Getter(s) and Setter(s)
    public int getId() {
        return id;
    }



    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public String toString(){
        return "Task{" + "id=" + id + ", description='" + description + '\'' + '}';
    }
}
