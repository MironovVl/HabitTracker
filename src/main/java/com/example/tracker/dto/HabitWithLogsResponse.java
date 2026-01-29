package com.example.tracker.dto;

import com.example.tracker.entity.HabitLog;
import java.util.List;

public class HabitWithLogsResponse {
    private Long id;
    private String name;
    private String description;
    private List<HabitLog> pendingLogs;

    public HabitWithLogsResponse(Long id, String name, String description, List<HabitLog> pendingLogs) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.pendingLogs = pendingLogs;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public List<HabitLog> getPendingLogs() { return pendingLogs; }
}
