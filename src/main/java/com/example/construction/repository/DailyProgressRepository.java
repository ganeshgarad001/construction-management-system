package com.example.construction.repository;

import com.example.construction.model.DailyProgress;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DailyProgressRepository extends JpaRepository<DailyProgress, Long> {
}
