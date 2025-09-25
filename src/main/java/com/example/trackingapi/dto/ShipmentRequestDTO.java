package com.example.trackingapi.dto;

import jakarta.validation.constraints.NotBlank;

public class ShipmentRequestDTO {

    @NotBlank(message = "Descrição é obrigatória")
    private String description;

    @NotBlank(message = "Remetente é obrigatório")
    private String sender;

    @NotBlank(message = "Destinatário é obrigatório")
    private String recipient;

    @NotBlank(message = "Endereço de origem é obrigatório")
    private String originAddress;

    @NotBlank(message = "Endereço de destino é obrigatório")
    private String destinationAddress;

    // Getters e Setters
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
}