package com.example.appointment.model;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * Author: Cva
 */
@Entity
public class Slot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    @ManyToOne(optional = false)
    private Provider provider;

    private boolean booked = false;

    public Slot() {}

    public Slot(LocalDateTime startTime, LocalDateTime endTime, Provider provider) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.provider = provider;
    }

    public Long getId() { return id; }
    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
    public Provider getProvider() { return provider; }
    public void setProvider(Provider provider) { this.provider = provider; }
    public boolean isBooked() { return booked; }
    public void setBooked(boolean booked) { this.booked = booked; }
}
