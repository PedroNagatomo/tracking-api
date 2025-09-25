package com.example.trackingapi.service;

import com.example.trackingapi.dto.ShipmentRequestDTO;
import com.example.trackingapi.dto.ShipmentResponseDTO;
import com.example.trackingapi.dto.TrackingEventDTO;
import com.example.trackingapi.model.Shipment;
import com.example.trackingapi.model.ShipmentStatus;
import com.example.trackingapi.model.TrackingEvent;
import com.example.trackingapi.repository.ShipmentRepository;
import com.example.trackingapi.repository.TrackingEventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class ShipmentService {

    @Autowired
    private ShipmentRepository shipmentRepository;

    @Autowired
    private TrackingEventRepository trackingEventRepository;

    public ShipmentResponseDTO createShipment(ShipmentRequestDTO requestDTO) {
        Shipment shipment = new Shipment();
        shipment.setTrackingCode(generateTrackingCode());
        shipment.setDescription(requestDTO.getDescription());
        shipment.setSender(requestDTO.getSender());
        shipment.setRecipient(requestDTO.getRecipient());
        shipment.setOriginAddress(requestDTO.getOriginAddress());
        shipment.setDestinationAddress(requestDTO.getDestinationAddress());
        shipment.setStatus(ShipmentStatus.CREATED);

        Shipment savedShipment = shipmentRepository.save(shipment);

        // Criar evento inicial
        TrackingEvent initialEvent = new TrackingEvent(
                savedShipment,
                ShipmentStatus.CREATED,
                "Encomenda criada no sistema",
                requestDTO.getOriginAddress()
        );
        trackingEventRepository.save(initialEvent);

        return convertToDTO(savedShipment);
    }

    public ShipmentResponseDTO trackShipment(String trackingCode) {
        Shipment shipment = shipmentRepository.findByTrackingCode(trackingCode)
                .orElseThrow(() -> new RuntimeException("Encomenda não encontrada"));
        return convertToDTO(shipment);
    }

    public List<ShipmentResponseDTO> getAllShipments() {
        return shipmentRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ShipmentResponseDTO updateShipmentStatus(String trackingCode, ShipmentStatus newStatus, String description, String location) {
        Shipment shipment = shipmentRepository.findByTrackingCode(trackingCode)
                .orElseThrow(() -> new RuntimeException("Encomenda não encontrada"));

        shipment.setStatus(newStatus);
        Shipment updatedShipment = shipmentRepository.save(shipment);

        // Criar novo evento de rastreamento
        TrackingEvent trackingEvent = new TrackingEvent(
                updatedShipment,
                newStatus,
                description,
                location
        );
        trackingEventRepository.save(trackingEvent);

        return convertToDTO(updatedShipment);
    }

    private String generateTrackingCode() {
        String code;
        do {
            code = "TR" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        } while (shipmentRepository.existsByTrackingCode(code));
        return code;
    }

    private ShipmentResponseDTO convertToDTO(Shipment shipment) {
        ShipmentResponseDTO dto = new ShipmentResponseDTO();
        dto.setId(shipment.getId());
        dto.setTrackingCode(shipment.getTrackingCode());
        dto.setDescription(shipment.getDescription());
        dto.setSender(shipment.getSender());
        dto.setRecipient(shipment.getRecipient());
        dto.setOriginAddress(shipment.getOriginAddress());
        dto.setDestinationAddress(shipment.getDestinationAddress());
        dto.setStatus(shipment.getStatus());
        dto.setCreatedAt(shipment.getCreatedAt());
        dto.setUpdatedAt(shipment.getUpdatedAt());

        // Carregar eventos de rastreamento
        List<TrackingEvent> events = trackingEventRepository.findByShipmentIdOrderByEventDateDesc(shipment.getId());
        List<TrackingEventDTO> eventDTOs = events.stream()
                .map(this::convertEventToDTO)
                .collect(Collectors.toList());
        dto.setTrackingEvents(eventDTOs);

        return dto;
    }

    private TrackingEventDTO convertEventToDTO(TrackingEvent event) {
        TrackingEventDTO dto = new TrackingEventDTO();
        dto.setId(event.getId());
        dto.setStatus(event.getStatus());
        dto.setDescription(event.getDescription());
        dto.setLocation(event.getLocation());
        dto.setEventDate(event.getEventDate());
        return dto;
    }
}