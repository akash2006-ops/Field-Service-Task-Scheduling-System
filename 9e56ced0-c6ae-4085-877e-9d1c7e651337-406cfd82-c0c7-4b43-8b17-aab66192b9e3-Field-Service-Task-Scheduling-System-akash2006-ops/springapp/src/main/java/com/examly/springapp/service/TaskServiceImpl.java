package com.examly.springapp.service;

import com.examly.springapp.model.Task;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TaskServiceImpl implements TaskService {
  
  @Autowired
  private TaskRepository taskRepository;
  
  @Override
  public Task saveTask(Task task) {
    return taskRepository.save(task);
  }
  
  @Override
  public List<Task> getAllTasks() {
    return taskRepository.findAll();
  }
  
  @Override
  public Optional<Task> getTaskById(Long id) {
    return taskRepository.findById(id);
  }
  
  @Override
  public Task updateTask(Task task) {
    return taskRepository.save(task);
  }
  
  @Override
  public void deleteTask(Long id) {
    taskRepository.deleteById(id);
  }
  
  @Override
  public Page<Task> getAllTasks(Pageable pageable) {
    return taskRepository.findAll(pageable);
  }
  
  @Override
  public List<Task> getTasksByUser(User user) {
    return taskRepository.findByCreatedBy(user);
  }
  
  @Override
  public List<Task> getTasksByStatus(String status) {
    return taskRepository.findByStatus(status);
  }
}
