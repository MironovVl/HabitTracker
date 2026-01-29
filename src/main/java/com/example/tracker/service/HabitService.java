package com.example.tracker.service;

import com.example.tracker.dto.HabitResponse;
import com.example.tracker.dto.HabitStatsResponse;
import com.example.tracker.dto.HabitWithLogsResponse;
import com.example.tracker.entity.Habit;
import com.example.tracker.entity.HabitLog;
import com.example.tracker.exception.HabitNotFoundException;
import com.example.tracker.repository.HabitLogRepository;
import com.example.tracker.repository.HabitRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class HabitService {

    private final HabitRepository habitRepository;
    private final HabitLogRepository habitLogRepository;

    public HabitService(HabitRepository habitRepository,
                        HabitLogRepository habitLogRepository) {
        this.habitRepository = habitRepository;
        this.habitLogRepository = habitLogRepository;
    }

    public List<HabitResponse> getAll() {
        return habitRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private HabitResponse toResponse(Habit habit) {
        return new HabitResponse(
                habit.getId(),
                habit.getName(),
                habit.getDescription()
        );
    }

    public HabitResponse getById(Long id) {
        Habit habit = habitRepository.findById(id)
                .orElseThrow(() -> new HabitNotFoundException(id));

        return toResponse(habit);
    }

    public HabitResponse create(String name, String description) {
        Habit habit = new Habit();
        habit.setName(name);
        habit.setDescription(description);
        habit.setCreatedAt(LocalDateTime.now());

        Habit saved = habitRepository.save(habit);

        return new HabitResponse(
                saved.getId(),
                saved.getName(),
                saved.getDescription()
        );
    }

    public HabitResponse update(Long id, String name, String description) {
        Habit habit = habitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Habit not found"));
        habit.setName(name);
        habit.setDescription(description);
        Habit updated = habitRepository.save(habit);
        return new HabitResponse(updated.getId(), updated.getName(), updated.getDescription());
    }

    public void delete(Long id) {
        habitRepository.deleteById(id);
    }

    public List<HabitLog> getLogs(Long habitId) {
        return habitLogRepository.findByHabitId(habitId);
    }

    public HabitLog createLog(Long habitId, LocalDate date, boolean completed) {
        Habit habit = habitRepository.findById(habitId)
                .orElseThrow(() -> new RuntimeException("Habit not found"));

        // Создать новый лог
        HabitLog log = new HabitLog();
        log.setHabit(habit);       // обязательно существующая привычка
        log.setDate(date);
        log.setCompleted(completed);

        return habitLogRepository.save(log);
    }

    public List<HabitLog> getPendingLogs(Long habitId) {
        return habitLogRepository.findByHabitIdAndCompletedFalse(habitId);
    }

    public HabitWithLogsResponse getHabitWithPendingLogs(Long habitId) {
        Habit habit = habitRepository.findById(habitId)
                .orElseThrow(() -> new RuntimeException("Habit not found"));

        List<HabitLog> pendingLogs = habitLogRepository.findByHabitIdAndCompletedFalse(habitId);

        return new HabitWithLogsResponse(
                habit.getId(),
                habit.getName(),
                habit.getDescription(),
                pendingLogs
        );
    }

    public HabitStatsResponse getHabitStats(Long habitId) {
        Habit habit = habitRepository.findById(habitId)
                .orElseThrow(() -> new RuntimeException("Habit not found"));

        int totalLogs = habitLogRepository.findByHabitId(habitId).size();
        int completedLogs = habitLogRepository.findByHabitIdAndCompletedTrue(habitId).size();
        int pendingLogs = totalLogs - completedLogs;

        return new HabitStatsResponse(
                habit.getId(),
                habit.getName(),
                totalLogs,
                completedLogs,
                pendingLogs
        );
    }

    public List<HabitStatsResponse> getAllHabitsStats() {
        List<Habit> habits = habitRepository.findAll();

        return habits.stream().map(habit -> {
            Long habitId = habit.getId();

            int totalLogs = habitLogRepository.findByHabitId(habitId).size();
            int completedLogs =
                    habitLogRepository.findByHabitIdAndCompletedTrue(habitId).size();
            int pendingLogs = totalLogs - completedLogs;

            return new HabitStatsResponse(
                    habitId,
                    habit.getName(),
                    totalLogs,
                    completedLogs,
                    pendingLogs
            );
        }).toList();
    }

}
