package com.example.trackingapi.dto;

import com.example.trackingapi.model.ShipmentStatus;
import java.time.LocalDateTime;

public class TrackingEventDTO {
    private Long id;
    private ShipmentStatus status;
    private String description;
    private String location;
    private LocalDateTime eventDate;

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public ShipmentStatus getStatus() { return status; }
    public void setStatus(ShipmentStatus status) { this.status = status; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public LocalDateTime getEventDate() { return eventDate; }
    public void setEventDate(LocalDateTime eventDate) { this.eventDate = eventDate; }
}