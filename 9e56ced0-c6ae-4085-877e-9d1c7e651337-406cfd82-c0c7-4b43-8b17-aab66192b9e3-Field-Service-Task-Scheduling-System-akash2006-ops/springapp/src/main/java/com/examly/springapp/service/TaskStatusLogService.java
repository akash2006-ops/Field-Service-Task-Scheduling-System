package com.examly.springapp.service;

import com.examly.springapp.model.Task;
import com.examly.springapp.model.TaskStatusLog;
import java.util.List;
import java.util.Optional;

public interface TaskStatusLogService {
  TaskStatusLog saveTaskStatusLog(TaskStatusLog taskStatusLog);
  List<TaskStatusLog> getAllTaskStatusLogs();
  Optional<TaskStatusLog> getTaskStatusLogById(Long id);
  TaskStatusLog updateTaskStatusLog(TaskStatusLog taskStatusLog);
  void deleteTaskStatusLog(Long id);
  List<TaskStatusLog> getLogsByTask(Task task);
  List<TaskStatusLog> getLogsByOldStatus(String oldStatus);
}
