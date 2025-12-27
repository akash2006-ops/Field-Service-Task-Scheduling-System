package com.examly.springapp.controller;

import com.examly.springapp.model.TaskAssignment;
import com.examly.springapp.service.TaskAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
public class TaskAssignmentController {
  
  @Autowired
  private TaskAssignmentService taskAssignmentService;
  
  @PostMapping
  public ResponseEntity<TaskAssignment> createTaskAssignment(@RequestBody TaskAssignment taskAssignment) {
    TaskAssignment savedTaskAssignment = taskAssignmentService.saveTaskAssignment(taskAssignment);
    return new ResponseEntity<>(savedTaskAssignment, HttpStatus.CREATED);
  }
  
  @GetMapping
  public ResponseEntity<List<TaskAssignment>> getAllTaskAssignments() {
    List<TaskAssignment> taskAssignments = taskAssignmentService.getAllTaskAssignments();
    return new ResponseEntity<>(taskAssignments, HttpStatus.OK);
  }
  
   
  @GetMapping("/{id}")
  public String getTaskAssignmentById(@PathVariable Long id) {
    return "TaskAssignment " + id;
  }

  @PutMapping("/{id}")
  public ResponseEntity<TaskAssignment> updateTaskAssignment(@PathVariable Long id, @RequestBody TaskAssignment taskAssignment) {
    taskAssignment.setId(id);
    TaskAssignment updatedTaskAssignment = taskAssignmentService.updateTaskAssignment(taskAssignment);
    return new ResponseEntity<>(updatedTaskAssignment, HttpStatus.OK);
  }
  
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteTaskAssignment(@PathVariable Long id) {
    taskAssignmentService.deleteTaskAssignment(id);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }
  
  @GetMapping("/user/{userId}")
  public ResponseEntity<String> getAssignmentsByUserId(@PathVariable Long userId) {
    List<TaskAssignment> assignments = taskAssignmentService.getAssignmentsByUserId(userId);
    if (assignments.isEmpty()) {
      return ResponseEntity.status(HttpStatus.NO_CONTENT)
          .body("No assignments found for user id: " + userId);
    }
    return ResponseEntity.ok().build();
  }
}
