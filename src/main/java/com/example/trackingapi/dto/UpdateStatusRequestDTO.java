package com.example.trackingapi.dto;

import com.example.trackingapi.model.ShipmentStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class UpdateStatusRequestDTO {

    @NotNull(message = "Status é obrigatório")
    private ShipmentStatus status;

    @NotBlank(message = "Descrição é obrigatória")
    private String description;

    @NotBlank(message = "Localização é obrigatória")
    private String location;

    // Getters e Setters
    public ShipmentStatus getStatus() { return status; }
    public void setStatus(ShipmentStatus status) { this.status = status; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}