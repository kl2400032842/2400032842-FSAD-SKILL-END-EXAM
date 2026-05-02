package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.service.ShipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shipments")
public class ShipmentController {

    @Autowired
    private ShipmentService shipmentService;

    // Operation 1: Add Shipment (POST)
    @PostMapping
    public ResponseEntity<?> addShipment(@RequestBody Shipment shipment) {
        try {
            // Validate that Shipment ID is provided
            if (shipment.getShipmentId() == null) {
                return ResponseEntity.badRequest().body("Error: Shipment ID must be provided and cannot be null!");
            }
            
            Shipment savedShipment = shipmentService.addShipment(shipment);
            return new ResponseEntity<>(savedShipment, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Operation 2: Update Shipment (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<?> updateShipment(@PathVariable Long id, @RequestBody Shipment shipment) {
        try {
            Shipment updatedShipment = shipmentService.updateShipment(id, shipment);
            return ResponseEntity.ok(updatedShipment);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
    
    // Additional GET endpoint to view all shipments (optional, for testing)
    @GetMapping
    public ResponseEntity<List<Shipment>> getAllShipments() {
        return ResponseEntity.ok(shipmentService.getAllShipments());
    }
    
    // Additional GET endpoint to view shipment by ID (optional, for testing)
    @GetMapping("/{id}")
    public ResponseEntity<?> getShipmentById(@PathVariable Long id) {
        try {
            Shipment shipment = shipmentService.getShipmentById(id);
            return ResponseEntity.ok(shipment);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}