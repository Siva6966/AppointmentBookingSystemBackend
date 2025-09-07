package com.example.appointment.repository;

import com.example.appointment.model.Slot;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Author: Cva
 */
public interface SlotRepository extends JpaRepository<Slot, Long> {
    List<Slot> findByProviderIdAndStartTimeBetween(Long providerId, LocalDateTime from, LocalDateTime to);
    List<Slot> findByProviderIdAndBookedFalse(Long providerId);
}
