package com.example.tracker.dto;

public class CreateHabitRequest {

    private String name;
    private String description;

    // Пустой конструктор обязательно
    public CreateHabitRequest() { }

    // Конструктор для удобства (не обязательно)
    public CreateHabitRequest(String name, String description) {
        this.name = name;
        this.description = description;
    }

    // Геттеры
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    // Сеттеры
    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
