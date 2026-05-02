package com.klef.fsad.exam.model;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity
@Table(name = "shipment")
public class Shipment {

    @Id
    @NotNull(message = "Shipment ID must not be null")
    @Column(name = "shipment_id", nullable = false)
    private Long shipmentId;  // MUST be provided manually, not auto-generated

    @Column(name = "name", length = 100)
    private String name;

    @Column(name = "date")
    private LocalDate date;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "source_location", length = 100)
    private String sourceLocation;

    @Column(name = "destination_location", length = 100)
    private String destinationLocation;

    @Column(name = "weight")
    private Double weight;

    @Column(name = "tracking_number", length = 50, unique = true)
    private String trackingNumber;

    // Default No-argument Constructor (required by JPA)
    public Shipment() {
    }

    // Constructor with all fields
    public Shipment(Long shipmentId, String name, LocalDate date, String status, 
                    String sourceLocation, String destinationLocation, 
                    Double weight, String trackingNumber) {
        this.shipmentId = shipmentId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.sourceLocation = sourceLocation;
        this.destinationLocation = destinationLocation;
        this.weight = weight;
        this.trackingNumber = trackingNumber;
    }

    // Getter for shipmentId
    public Long getShipmentId() {
        return shipmentId;
    }

    // Setter for shipmentId
    public void setShipmentId(Long shipmentId) {
        this.shipmentId = shipmentId;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for date
    public LocalDate getDate() {
        return date;
    }

    // Setter for date
    public void setDate(LocalDate date) {
        this.date = date;
    }

    // Getter for status
    public String getStatus() {
        return status;
    }

    // Setter for status
    public void setStatus(String status) {
        this.status = status;
    }

    // Getter for sourceLocation
    public String getSourceLocation() {
        return sourceLocation;
    }

    // Setter for sourceLocation
    public void setSourceLocation(String sourceLocation) {
        this.sourceLocation = sourceLocation;
    }

    // Getter for destinationLocation
    public String getDestinationLocation() {
        return destinationLocation;
    }

    // Setter for destinationLocation
    public void setDestinationLocation(String destinationLocation) {
        this.destinationLocation = destinationLocation;
    }

    // Getter for weight
    public Double getWeight() {
        return weight;
    }

    // Setter for weight
    public void setWeight(Double weight) {
        this.weight = weight;
    }

    // Getter for trackingNumber
    public String getTrackingNumber() {
        return trackingNumber;
    }

    // Setter for trackingNumber
    public void setTrackingNumber(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    // toString method for debugging
    @Override
    public String toString() {
        return "Shipment{" +
                "shipmentId=" + shipmentId +
                ", name='" + name + '\'' +
                ", date=" + date +
                ", status='" + status + '\'' +
                ", sourceLocation='" + sourceLocation + '\'' +
                ", destinationLocation='" + destinationLocation + '\'' +
                ", weight=" + weight +
                ", trackingNumber='" + trackingNumber + '\'' +
                '}';
    }

    // equals method (optional but good practice)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Shipment shipment = (Shipment) o;
        return shipmentId != null && shipmentId.equals(shipment.shipmentId);
    }

    // hashCode method (optional but good practice)
    @Override
    public int hashCode() {
        return shipmentId != null ? shipmentId.hashCode() : 0;
    }
}