package com.example.trackingapi.model;

public enum ShipmentStatus {
    CREATED("Encomenda criada"),
    COLLECTED("Coletada"),
    IN_TRANSIT("Em trânsito"),
    OUT_FOR_DELIVERY("Saiu para entrega"),
    DELIVERED("Entregue"),
    FAILED_DELIVERY("Falha na entrega"),
    RETURNED("Devolvida");

    private final String description;

    ShipmentStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
