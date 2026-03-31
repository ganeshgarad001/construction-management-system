package com.example.construction.repository;

import com.example.construction.model.Task;
import com.example.construction.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    long countByStatus(TaskStatus status);
    List<Task> findByDeadlineBetweenAndStatusNot(LocalDate start, LocalDate end, TaskStatus status);
}
