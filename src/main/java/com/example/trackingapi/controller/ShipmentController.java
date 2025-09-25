package com.example.trackingapi.controller;

import com.example.trackingapi.dto.ShipmentRequestDTO;
import com.example.trackingapi.dto.ShipmentResponseDTO;
import com.example.trackingapi.dto.UpdateStatusRequestDTO;
import com.example.trackingapi.service.ShipmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/shipments")
@CrossOrigin(origins = "*")
public class ShipmentController {

    @Autowired
    private ShipmentService shipmentService;

    @PostMapping
    public ResponseEntity<ShipmentResponseDTO> createShipment(@Valid @RequestBody ShipmentRequestDTO requestDTO) {
        ShipmentResponseDTO responseDTO = shipmentService.createShipment(requestDTO);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @GetMapping("/{trackingCode}")
    public ResponseEntity<ShipmentResponseDTO> trackShipment(@PathVariable String trackingCode) {
        ShipmentResponseDTO responseDTO = shipmentService.trackShipment(trackingCode);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping
    public ResponseEntity<List<ShipmentResponseDTO>> getAllShipments() {
        List<ShipmentResponseDTO> shipments = shipmentService.getAllShipments();
        return ResponseEntity.ok(shipments);
    }

    @PutMapping("/{trackingCode}/status")
    public ResponseEntity<ShipmentResponseDTO> updateShipmentStatus(
            @PathVariable String trackingCode,
            @Valid @RequestBody UpdateStatusRequestDTO requestDTO) {
        ShipmentResponseDTO responseDTO = shipmentService.updateShipmentStatus(
                trackingCode,
                requestDTO.getStatus(),
                requestDTO.getDescription(),
                requestDTO.getLocation()
        );
        return ResponseEntity.ok(responseDTO);
    }
}