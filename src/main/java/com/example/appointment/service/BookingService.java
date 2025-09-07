package com.example.appointment.service;

import com.example.appointment.model.Appointment;
import com.example.appointment.model.Slot;
import com.example.appointment.repository.AppointmentRepository;
import com.example.appointment.repository.SlotRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Author: Cva
 */
@Service
@Transactional
public class BookingService {
    private final AppointmentRepository appointmentRepository;
    private final SlotRepository slotRepository;

    public BookingService(AppointmentRepository appointmentRepository, SlotRepository slotRepository) {
        this.appointmentRepository = appointmentRepository;
        this.slotRepository = slotRepository;
    }

    public Appointment bookAppointment(Appointment appt) {
        Slot slot = slotRepository.findById(appt.getSlot().getId())
                .orElseThrow(() -> new IllegalArgumentException("Slot not found"));
        if (slot.isBooked()) {
            throw new IllegalStateException("Slot already booked");
        }
        slot.setBooked(true);
        slotRepository.save(slot);
        return appointmentRepository.save(appt);
    }
}
