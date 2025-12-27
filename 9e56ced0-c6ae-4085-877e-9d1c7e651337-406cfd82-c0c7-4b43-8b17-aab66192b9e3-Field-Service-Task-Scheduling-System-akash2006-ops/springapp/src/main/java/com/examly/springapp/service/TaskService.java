package com.examly.springapp.service;

import com.examly.springapp.model.Task;
import com.examly.springapp.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface TaskService {
  Task saveTask(Task task);
  List<Task> getAllTasks();
  Optional<Task> getTaskById(Long id);
  Task updateTask(Task task);
  void deleteTask(Long id);
  Page<Task> getAllTasks(Pageable pageable);
  List<Task> getTasksByUser(User user);
  List<Task> getTasksByStatus(String status);
}