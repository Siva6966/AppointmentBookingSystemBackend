package com.example.appointment.controller;

import com.example.appointment.model.Slot;
import com.example.appointment.repository.SlotRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Author: Cva
 */
@RestController
@RequestMapping("/api/slots")
@CrossOrigin(origins = "*")
public class SlotController {
    private final SlotRepository repo;

    public SlotController(SlotRepository repo) { this.repo = repo; }

    @GetMapping("/provider/{pid}")
    public List<Slot> byProvider(@PathVariable Long pid) {
        return repo.findByProviderIdAndBookedFalse(pid);
    }
}
