package com.app.testing_app.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "nasabah")
public class Nasabah {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @JsonProperty("Nama")
    @Column(name = "nama", nullable = false, length = 200)
    private String nama;
    @JsonProperty("NIK")
    @Column(name = "nik", nullable = false, unique = true)
    private String nik;
    @JsonProperty("NOHP")
    @Column(name = "no_hp", nullable = false, unique = true)
    private String noHp;
    @JsonProperty("EMAIL")
    @Column(name = "email", nullable = false, unique = true)
    private String email;
    @JsonProperty("DOB")
    @Column(name = "dob", nullable = false)
    private LocalDate dob;
}
