package com.app.testing_app.service;

import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.app.testing_app.entity.Nasabah;
import com.app.testing_app.repository.NasabahRepository;

@Configuration
public class NasabahSeederService {

    @Bean
    CommandLineRunner seedNasabah(NasabahRepository nasabahRepository){
        return args -> {
            if (nasabahRepository.count() == 0) {
                nasabahRepository.save(Nasabah.builder()
                        .nama("Nama1")
                        .nik("NIK1")
                        .noHp("0812345")
                        .email("nama1@gmail.com")
                        .dob(LocalDate.of(1988, 2, 1))
                        .build());

                nasabahRepository.save(Nasabah.builder()
                        .nama("Nama2")
                        .nik("NIK2")
                        .noHp("0812346")
                        .email("nama2@gmail.com")
                        .dob(LocalDate.of(1989, 2, 1))
                        .build());

                nasabahRepository.save(Nasabah.builder()
                        .nama("Nama3")
                        .nik("NIK3")
                        .noHp("0812347")
                        .email("nama3@gmail.com")
                        .dob(LocalDate.of(1987, 2, 1))
                        .build());
            }
        };
    }

}
