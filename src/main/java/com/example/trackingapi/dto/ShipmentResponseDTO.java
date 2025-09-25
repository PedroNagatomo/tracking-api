package com.example.trackingapi.dto;

import com.example.trackingapi.model.ShipmentStatus;
import java.time.LocalDateTime;
import java.util.List;

public class ShipmentResponseDTO {
    private Long id;
    private String trackingCode;
    private String description;
    private String sender;
    private String recipient;
    private String originAddress;
    private String destinationAddress;
    private ShipmentStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<TrackingEventDTO> trackingEvents;

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTrackingCode() { return trackingCode; }
    public void setTrackingCode(String trackingCode) { this.trackingCode = trackingCode; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }

    public String getRecipient() { return recipient; }
    public void setRecipient(String recipient) { this.recipient = recipient; }

    public String getOriginAddress() { return originAddress; }
    public void setOriginAddress(String originAddress) { this.originAddress = originAddress; }

    public String getDestinationAddress() { return destinationAddress; }
    public void setDestinationAddress(String destinationAddress) { this.destinationAddress = destinationAddress; }

    public ShipmentStatus getStatus() { return status; }
    public void setStatus(ShipmentStatus status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public List<TrackingEventDTO> getTrackingEvents() { return trackingEvents; }
    public void setTrackingEvents(List<TrackingEventDTO> trackingEvents) { this.trackingEvents = trackingEvents; }
}