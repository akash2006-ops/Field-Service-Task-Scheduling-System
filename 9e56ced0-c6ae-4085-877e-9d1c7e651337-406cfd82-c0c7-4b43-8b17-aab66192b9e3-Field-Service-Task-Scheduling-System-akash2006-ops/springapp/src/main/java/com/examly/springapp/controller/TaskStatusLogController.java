package com.examly.springapp.controller;

import com.examly.springapp.model.Task;
import com.examly.springapp.model.TaskStatusLog;
import com.examly.springapp.service.TaskService;
import com.examly.springapp.service.TaskStatusLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/status-logs")
public class TaskStatusLogController {
  
  @Autowired
  private TaskStatusLogService taskStatusLogService;
  
  @Autowired
  private TaskService taskService;
  
  @PostMapping
  public ResponseEntity<TaskStatusLog> createTaskStatusLog(@RequestBody TaskStatusLog taskStatusLog) {
    TaskStatusLog savedTaskStatusLog = taskStatusLogService.saveTaskStatusLog(taskStatusLog);
    return new ResponseEntity<>(savedTaskStatusLog, HttpStatus.CREATED);
  }
  
  @GetMapping
  public ResponseEntity<List<TaskStatusLog>> getAllTaskStatusLogs() {
    List<TaskStatusLog> taskStatusLogs = taskStatusLogService.getAllTaskStatusLogs();
    return new ResponseEntity<>(taskStatusLogs, HttpStatus.OK);
  }
  
  @GetMapping("/{id}")
  public ResponseEntity<TaskStatusLog> getTaskStatusLogById(@PathVariable Long id) {
    Optional<TaskStatusLog> taskStatusLog = taskStatusLogService.getTaskStatusLogById(id);
    if (taskStatusLog.isPresent()) {
      return ResponseEntity.ok(taskStatusLog.get());
    }
    return ResponseEntity.notFound().build();
  }
  
  @GetMapping("/task/{taskId}")
  public ResponseEntity<List<TaskStatusLog>> getLogsByTask(@PathVariable Long taskId) {
    Optional<Task> taskOpt = taskService.getTaskById(taskId);
    if (taskOpt.isPresent()) {
      List<TaskStatusLog> logs = taskStatusLogService.getLogsByTask(taskOpt.get());
      return ResponseEntity.ok(logs);
    }
    return ResponseEntity.notFound().build();
  }
  
  @PutMapping("/{id}")
  public ResponseEntity<TaskStatusLog> updateTaskStatusLog(@PathVariable Long id, @RequestBody TaskStatusLog taskStatusLog) {
    taskStatusLog.setId(id);
    TaskStatusLog updatedTaskStatusLog = taskStatusLogService.updateTaskStatusLog(taskStatusLog);
    return new ResponseEntity<>(updatedTaskStatusLog, HttpStatus.OK);
  }
  
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteTaskStatusLog(@PathVariable Long id) {
    taskStatusLogService.deleteTaskStatusLog(id);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }
  
  @GetMapping("/old/{oldStatus}")
  public ResponseEntity<String> getLogsByOldStatus(@PathVariable String oldStatus) {
    List<TaskStatusLog> logs = taskStatusLogService.getLogsByOldStatus(oldStatus);
    if (logs.isEmpty()) {
      return ResponseEntity.status(HttpStatus.NO_CONTENT)
          .body("No logs found with oldStatus: " + oldStatus);
    }
    return ResponseEntity.ok().build();
  }
}
