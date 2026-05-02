package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.repository.ShipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ShipmentService {

    @Autowired
    private ShipmentRepository shipmentRepository;

    // Operation 1: Add Shipment (POST)
    public Shipment addShipment(Shipment shipment) {
        // Check if shipment ID already exists
        if (shipmentRepository.existsById(shipment.getShipmentId())) {
            throw new RuntimeException("Shipment with ID " + shipment.getShipmentId() + " already exists!");
        }
        return shipmentRepository.save(shipment);
    }

    // Operation 2: Update Shipment (PUT)
    public Shipment updateShipment(Long id, Shipment updatedShipment) {
        Optional<Shipment> existingOptional = shipmentRepository.findById(id);
        
        if (existingOptional.isPresent()) {
            Shipment existingShipment = existingOptional.get();
            
            // Update only the fields that are provided (non-null)
            if (updatedShipment.getName() != null) {
                existingShipment.setName(updatedShipment.getName());
            }
            if (updatedShipment.getDate() != null) {
                existingShipment.setDate(updatedShipment.getDate());
            }
            if (updatedShipment.getStatus() != null) {
                existingShipment.setStatus(updatedShipment.getStatus());
            }
            if (updatedShipment.getSourceLocation() != null) {
                existingShipment.setSourceLocation(updatedShipment.getSourceLocation());
            }
            if (updatedShipment.getDestinationLocation() != null) {
                existingShipment.setDestinationLocation(updatedShipment.getDestinationLocation());
            }
            if (updatedShipment.getWeight() != null) {
                existingShipment.setWeight(updatedShipment.getWeight());
            }
            if (updatedShipment.getTrackingNumber() != null) {
                existingShipment.setTrackingNumber(updatedShipment.getTrackingNumber());
            }
            
            return shipmentRepository.save(existingShipment);
        } else {
            throw new RuntimeException("Shipment not found with ID: " + id);
        }
    }
    
    // Additional method to get all shipments (optional, for testing)
    public java.util.List<Shipment> getAllShipments() {
        return shipmentRepository.findAll();
    }
    
    // Additional method to get shipment by ID (optional, for testing)
    public Shipment getShipmentById(Long id) {
        return shipmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Shipment not found with ID: " + id));
    }
}