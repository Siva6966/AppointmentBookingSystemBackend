package com.example.appointment.repository;

import com.example.appointment.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Author: Cva
 */
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {}
