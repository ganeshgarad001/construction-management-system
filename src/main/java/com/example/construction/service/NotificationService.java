package com.example.construction.service;

import com.example.construction.model.Task;
import com.example.construction.model.TaskStatus;
import com.example.construction.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class NotificationService {

    private final TaskRepository taskRepository;

    public NotificationService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getUpcomingDeadlineTasks() {
        LocalDate today = LocalDate.now();
        LocalDate nextTwoDays = today.plusDays(2);
        return taskRepository.findByDeadlineBetweenAndStatusNot(today, nextTwoDays, TaskStatus.COMPLETED);
    }
}
