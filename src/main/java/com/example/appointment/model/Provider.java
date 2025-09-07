package com.example.appointment.model;

import javax.persistence.*;

/**
 * Author: Cva
 */
@Entity
public class Provider {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String type; // e.g., Doctor, Salon, Consultant

    public Provider() {}
    public Provider(String name, String type) { this.name = name; this.type = type; }
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}
