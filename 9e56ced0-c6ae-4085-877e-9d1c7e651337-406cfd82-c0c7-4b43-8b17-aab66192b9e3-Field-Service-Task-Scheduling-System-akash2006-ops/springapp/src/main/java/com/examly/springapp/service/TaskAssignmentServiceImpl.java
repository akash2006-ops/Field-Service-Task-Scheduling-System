package com.examly.springapp.service;

import com.examly.springapp.model.TaskAssignment;
import com.examly.springapp.repository.TaskAssignmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TaskAssignmentServiceImpl implements TaskAssignmentService {
  
  @Autowired
  private TaskAssignmentRepository taskAssignmentRepository;
  
  @Override
  public TaskAssignment saveTaskAssignment(TaskAssignment taskAssignment) {
    return taskAssignmentRepository.save(taskAssignment);
  }
  
  @Override
  public List<TaskAssignment> getAllTaskAssignments() {
    return taskAssignmentRepository.findAll();
  }
  
  @Override
  public Optional<TaskAssignment> getTaskAssignmentById(Long id) {
    return taskAssignmentRepository.findById(id);
  }
  
  @Override
  public TaskAssignment updateTaskAssignment(TaskAssignment taskAssignment) {
    return taskAssignmentRepository.save(taskAssignment);
  }
  
  @Override
  public void deleteTaskAssignment(Long id) {
    taskAssignmentRepository.deleteById(id);
  }
  
  @Override
  public List<TaskAssignment> getAssignmentsByUserId(Long userId) {
    return taskAssignmentRepository.findByAssignedUserId(userId);
  }
}
