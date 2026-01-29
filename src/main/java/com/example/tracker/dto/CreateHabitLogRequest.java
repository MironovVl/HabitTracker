package com.example.tracker.dto;

import java.time.LocalDate;

public class CreateHabitLogRequest {
    private Long habitId;
    private LocalDate date;
    private boolean completed;

    public CreateHabitLogRequest() { }

    public Long getHabitId() { return habitId; }
    public void setHabitId(Long habitId) { this.habitId = habitId; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
}
