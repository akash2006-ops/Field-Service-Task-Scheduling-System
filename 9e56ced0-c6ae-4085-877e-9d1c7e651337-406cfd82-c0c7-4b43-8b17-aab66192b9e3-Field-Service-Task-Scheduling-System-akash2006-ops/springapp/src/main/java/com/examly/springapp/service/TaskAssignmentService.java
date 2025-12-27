package com.examly.springapp.service;

import com.examly.springapp.model.TaskAssignment;
import java.util.List;
import java.util.Optional;

public interface TaskAssignmentService {
  TaskAssignment saveTaskAssignment(TaskAssignment taskAssignment);
  List<TaskAssignment> getAllTaskAssignments();
  Optional<TaskAssignment> getTaskAssignmentById(Long id);
  TaskAssignment updateTaskAssignment(TaskAssignment taskAssignment);
  void deleteTaskAssignment(Long id);
  List<TaskAssignment> getAssignmentsByUserId(Long userId);
}
