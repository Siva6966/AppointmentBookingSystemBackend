package com.example.appointment.controller;

import com.example.appointment.model.Provider;
import com.example.appointment.repository.ProviderRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Author: Cva
 */
@RestController
@RequestMapping("/api/providers")
@CrossOrigin(origins = "*")
public class ProviderController {
    private final ProviderRepository providerRepository;

    public ProviderController(ProviderRepository providerRepository) {
        this.providerRepository = providerRepository;
    }

    @GetMapping
    public List<Provider> all() { return providerRepository.findAll(); }
}
