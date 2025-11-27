package org.example; // Ваш пакет

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Task {
    private Long id;
    private String title;
    private boolean completed;

    private LocalDate productDueDate;
    private LocalDateTime orderDeliveryDate;

    public Task(Long id, String title, boolean completed) {
        this.id = id;
        this.title = title;
        this.completed = completed;

        LocalDate now = LocalDate.now();
        LocalDateTime nowDateTime = LocalDateTime.now();

        this.productDueDate = now.plusDays(5);
        this.orderDeliveryDate = nowDateTime.plusDays(5);
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public boolean isCompleted() { return completed; }
    public LocalDate getProductDueDate() { return productDueDate; }
    public LocalDateTime getOrderDeliveryDate() { return orderDeliveryDate; }

    public void setTitle(String title) { this.title = title; }
    public void setCompleted(boolean completed) { this.completed = completed; }
}