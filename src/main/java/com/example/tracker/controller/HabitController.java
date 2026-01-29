package com.example.tracker.controller;

import com.example.tracker.dto.*;
import com.example.tracker.entity.HabitLog;
import com.example.tracker.service.HabitService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/habits")
public class HabitController {

    private final HabitService habitService;

    public HabitController(HabitService habitService) {
        this.habitService = habitService;
    }

    @GetMapping
    public List<HabitResponse> getAll() {
        return habitService.getAll();
    }

    @GetMapping("/{id}")
    public HabitResponse getById(@PathVariable Long id) {
        return habitService.getById(id);
    }

    @PostMapping
    public HabitResponse create(@RequestBody CreateHabitRequest request) {
        return habitService.create(request.getName(), request.getDescription());
    }

    @PutMapping("/{id}")
    public HabitResponse updateHabit(@PathVariable Long id, @RequestBody CreateHabitRequest request) {
        return habitService.update(id, request.getName(), request.getDescription());
    }

    @DeleteMapping("/{id}")
    public void deleteHabit(@PathVariable Long id) {
        habitService.delete(id);
    }

    @GetMapping("/{id}/logs")
    public List<HabitLog> getHabitLogs(@PathVariable Long id) {
        return habitService.getLogs(id);
    }

    @PostMapping("/logs")
    public HabitLog createHabitLog(@RequestBody CreateHabitLogRequest request) {
        return habitService.createLog(request.getHabitId(), request.getDate(), request.isCompleted());
    }

    @GetMapping("/{id}/logs/pending")
    public List<HabitLog> getPendingHabitLogs(@PathVariable Long id) {
        return habitService.getPendingLogs(id);
    }

    @GetMapping("/{id}/logs/pending-details")
    public HabitWithLogsResponse getHabitWithPendingLogs(@PathVariable Long id) {
        return habitService.getHabitWithPendingLogs(id);
    }

    @GetMapping("/{id}/stats")
    public HabitStatsResponse getHabitStats(@PathVariable Long id) {
        return habitService.getHabitStats(id);
    }

    @GetMapping("/stats")
    public List<HabitStatsResponse> getAllHabitsStats() {
        return habitService.getAllHabitsStats();
    }

}
