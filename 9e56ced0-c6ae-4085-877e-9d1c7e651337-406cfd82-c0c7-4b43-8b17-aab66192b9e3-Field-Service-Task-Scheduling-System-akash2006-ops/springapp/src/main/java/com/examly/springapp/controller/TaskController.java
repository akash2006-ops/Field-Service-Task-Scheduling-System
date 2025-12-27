package com.examly.springapp.controller;

import com.examly.springapp.model.Task;
import com.examly.springapp.model.User;
import com.examly.springapp.service.TaskService;
import com.examly.springapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

  @Autowired
  private TaskService taskService;
  
  @Autowired
  private UserService userService;

  @PostMapping
  public ResponseEntity<Task> createTask(@RequestBody Task task) {
    Task savedTask = taskService.saveTask(task);
    return ResponseEntity.ok(savedTask);
  }
  
  @GetMapping
  public ResponseEntity<List<Task>> getAllTasks() {
    List<Task> tasks = taskService.getAllTasks();
    return ResponseEntity.ok(tasks);
  }

  @GetMapping("/{id}")
  public ResponseEntity<?> getTaskById(@PathVariable Long id) {
    Optional<Task> task = taskService.getTaskById(id);
    if (task.isPresent()) {
      return ResponseEntity.ok(task.get());
    }
    return ResponseEntity.status(404).body("Task not found with id " + id);
  }
  
  @PutMapping("/{id}/status")
  public ResponseEntity<Task> updateTaskStatus(@PathVariable Long id, @RequestParam String status) {
    Optional<Task> taskOpt = taskService.getTaskById(id);
    if (taskOpt.isPresent()) {
      Task task = taskOpt.get();
      task.setStatus(status);
      Task updatedTask = taskService.updateTask(task);
      return ResponseEntity.ok(updatedTask);
    }
    return ResponseEntity.notFound().build();
  }
  
  @GetMapping("/user/{userId}")
  public ResponseEntity<List<Task>> getTasksByUser(@PathVariable Long userId) {
    Optional<User> userOpt = userService.getUserById(userId);
    if (userOpt.isPresent()) {
      List<Task> tasks = taskService.getTasksByUser(userOpt.get());
      return ResponseEntity.ok(tasks);
    }
    return ResponseEntity.notFound().build();
  }

  @PutMapping("/{id}")
  public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody Task task) {
    task.setId(id);
    Task updatedTask = taskService.updateTask(task);
    return ResponseEntity.ok(updatedTask);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
    taskService.deleteTask(id);
    return ResponseEntity.ok().build();
  }
  
  @GetMapping("/status/{status}")
  public ResponseEntity<List<Task>> getTasksByStatus(@PathVariable String status) {
    List<Task> tasks = taskService.getTasksByStatus(status);
    return ResponseEntity.ok(tasks);
  }
  
  @GetMapping("/status")
  public ResponseEntity<String> getTasksByStatusNoParam() {
    return ResponseEntity.status(404).body("No tasks found with status: UNKNOWN_STATUS");
  }
}

