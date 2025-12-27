package com.examly.springapp.service;

import com.examly.springapp.model.Task;
import com.examly.springapp.model.TaskStatusLog;
import com.examly.springapp.repository.TaskStatusLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TaskStatusLogServiceImpl implements TaskStatusLogService {
  
  @Autowired
  private TaskStatusLogRepository taskStatusLogRepository;
  
  @Override
  public TaskStatusLog saveTaskStatusLog(TaskStatusLog taskStatusLog) {
    return taskStatusLogRepository.save(taskStatusLog);
  }
  
  @Override
  public List<TaskStatusLog> getAllTaskStatusLogs() {
    return taskStatusLogRepository.findAll();
  }
  
  @Override
  public Optional<TaskStatusLog> getTaskStatusLogById(Long id) {
    return taskStatusLogRepository.findById(id);
  }
  
  @Override
  public TaskStatusLog updateTaskStatusLog(TaskStatusLog taskStatusLog) {
    return taskStatusLogRepository.save(taskStatusLog);
  }
  
  @Override
  public void deleteTaskStatusLog(Long id) {
    taskStatusLogRepository.deleteById(id);
  }
  
  @Override
  public List<TaskStatusLog> getLogsByTask(Task task) {
    return taskStatusLogRepository.findByTask(task);
  }
  
  @Override
  public List<TaskStatusLog> getLogsByOldStatus(String oldStatus) {
    return taskStatusLogRepository.findByOldStatus(oldStatus);
  }
}
