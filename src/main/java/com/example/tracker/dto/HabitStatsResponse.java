package com.example.tracker.dto;

public class HabitStatsResponse {
    private Long habitId;
    private String name;
    private int totalLogs;
    private int completedLogs;
    private int pendingLogs;
    private double completionRate; // процент выполнения

    public HabitStatsResponse(Long habitId, String name, int totalLogs, int completedLogs, int pendingLogs) {
        this.habitId = habitId;
        this.name = name;
        this.totalLogs = totalLogs;
        this.completedLogs = completedLogs;
        this.pendingLogs = pendingLogs;
        this.completionRate = totalLogs == 0 ? 0 : (completedLogs * 100.0 / totalLogs);
    }

    public Long getHabitId() { return habitId; }
    public String getName() { return name; }
    public int getTotalLogs() { return totalLogs; }
    public int getCompletedLogs() { return completedLogs; }
    public int getPendingLogs() { return pendingLogs; }
    public double getCompletionRate() { return completionRate; }
}
