package com.example.tracker.repository;

import java.util.List;
import com.example.tracker.entity.HabitLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface HabitLogRepository extends JpaRepository<HabitLog, Long> {

    List<HabitLog> findByHabitId(Long habitId);

    Optional<HabitLog> findByHabitIdAndDate(Long habitId, LocalDate date);
    List<HabitLog> findByHabitIdAndCompletedFalse(Long habitId);
    List<HabitLog> findByHabitIdAndCompletedTrue(Long habitId);
}
