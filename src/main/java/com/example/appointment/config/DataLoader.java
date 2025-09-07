package com.example.appointment.config;

import com.example.appointment.model.Provider;
import com.example.appointment.model.Slot;
import com.example.appointment.repository.ProviderRepository;
import com.example.appointment.repository.SlotRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

/**
 * Author: Cva
 */
@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner init(ProviderRepository pr, SlotRepository sr) {
        return args -> {
            if (pr.count() == 0) {
                Provider p1 = pr.save(new Provider("Dr. Anita Kapoor", "Doctor"));
                Provider p2 = pr.save(new Provider("Salon: Elegant Cuts", "Salon"));
                Provider p3 = pr.save(new Provider("Consult: John Doe", "Consultant"));
                // create slots for next 3 days
                LocalDateTime base = LocalDateTime.now().withHour(9).withMinute(0).withSecond(0).withNano(0);
                for (int d=0; d<3; d++) {
                    for (int h=0; h<8; h++) {
                        LocalDateTime s = base.plusDays(d).plusHours(h);
                        LocalDateTime e = s.plusMinutes(45);
                        sr.save(new Slot(s,e,p1));
                        sr.save(new Slot(s,e,p2));
                        sr.save(new Slot(s,e,p3));
                    }
                }
            }
        };
    }
}
