package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class TaskAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "task_id")
    private Task task;
    
    @ManyToOne
    @JoinColumn(name = "assigned_user_id")
    private User assignedUser;

    public TaskAssignment() {}

    public Long getId() { return id; }
    public Task getTask() { return task; }
    public User getAssignedUser() { return assignedUser; }
    
    public void setId(Long id) { this.id = id; }
    public void setTask(Task task) { this.task = task; }
    public void setAssignedUser(User assignedUser) { this.assignedUser = assignedUser; }
}
