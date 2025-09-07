package com.example.appointment.controller;

import com.example.appointment.model.Appointment;
import com.example.appointment.model.Slot;
import com.example.appointment.repository.SlotRepository;
import com.example.appointment.repository.ProviderRepository;
import com.example.appointment.repository.AppointmentRepository;
import com.example.appointment.service.BookingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Author: Cva
 */
@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {
    private final BookingService bookingService;
    private final SlotRepository slotRepository;
    private final ProviderRepository providerRepository;
    private final AppointmentRepository appointmentRepository;

    public AppointmentController(BookingService bookingService, SlotRepository slotRepository, ProviderRepository providerRepository, AppointmentRepository appointmentRepository) {
        this.bookingService = bookingService;
        this.slotRepository = slotRepository;
        this.providerRepository = providerRepository;
        this.appointmentRepository = appointmentRepository;
    }

    @GetMapping
    public List<com.example.appointment.model.Appointment> all() {
        return appointmentRepository.findAll();
    }

    @PostMapping("/book")
    public Appointment book(@RequestBody Appointment appt) {
        // simple validation
        ProviderRepository pr = providerRepository;
        if (!pr.existsById(appt.getProvider().getId())) {
            throw new IllegalArgumentException("Invalid provider");
        }
        return bookingService.bookAppointment(appt);
    }
}
