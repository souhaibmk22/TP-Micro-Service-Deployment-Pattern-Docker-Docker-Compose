package com.esi.msordonnance;

import com.esi.msordonnance.Entities.Medicament;
import com.esi.msordonnance.Entities.Ordonnance;
import com.esi.msordonnance.Repository.OrdonnanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cloud.openfeign.EnableFeignClients;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
@EnableFeignClients
@EnableCaching
@RequiredArgsConstructor
public class MsOrdonnanceApplication  implements CommandLineRunner {
    final OrdonnanceRepository ordonnanceRepository;

    public static void main(String[] args) {
        SpringApplication.run(MsOrdonnanceApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        if (ordonnanceRepository.count() > 0) {
            return;
        }

        ordonnanceRepository.saveAll(List.of(
                new Ordonnance(
                        1L,
                        LocalDate.now(),
                        List.of(
                                new Medicament(1L, "solipred", 5, "20mg", 500, null),
                                new Medicament(2L, "donicort", 15, "64mg", 650, null)
                        ),
                        1L,
                        2L,
                        null,
                        null
                ),
                new Ordonnance(
                        2L,
                        LocalDate.now(),
                        List.of(
                                new Medicament(3L, "augmentin", 7, "1000mg", 800, null),
                                new Medicament(4L, "Ebasta", 30, "10mg", 750, null)
                        ),
                        2L,
                        1L,
                        null,
                        null
                ),
                new Ordonnance(
                        3L,
                        LocalDate.now(),
                        List.of(
                                new Medicament(5L, "augmentin", 3, "1000mg", 800, null)
                        ),
                        1L,
                        3L,
                        null,
                        null
                )
        ));
    }
}
