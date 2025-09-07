package com.example.appointment.model;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * Author: Cva
 */
@Entity
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String customerEmail;
    private String paymentMode; // e.g., PAY_AT_OFFICE

    @ManyToOne(optional = false)
    private Provider provider;

    @OneToOne(optional = false)
    private Slot slot;

    private LocalDateTime createdAt = LocalDateTime.now();

    public Appointment() {}
    public Appointment(String customerName, String customerEmail, String paymentMode, Provider provider, Slot slot) {
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.paymentMode = paymentMode;
        this.provider = provider;
        this.slot = slot;
    }

    public Long getId() { return id; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }
    public String getPaymentMode() { return paymentMode; }
    public void setPaymentMode(String paymentMode) { this.paymentMode = paymentMode; }
    public Provider getProvider() { return provider; }
    public void setProvider(Provider provider) { this.provider = provider; }
    public Slot getSlot() { return slot; }
    public void setSlot(Slot slot) { this.slot = slot; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
