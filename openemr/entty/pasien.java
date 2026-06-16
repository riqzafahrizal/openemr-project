package com.example.openemr.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "pasien")
public class Pasien {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String nomorRekamMedis; // Contoh: RM-00123

    private String namaLengkap;
    private LocalDate tanggalLahir;

    // Constructor Kosong (Wajib untuk JPA)
    public Pasien() {}

    // Constructor Lengkap
    public Pasien(String nomorRekamMedis, String namaLengkap, LocalDate tanggalLahir) {
        this.nomorRekamMedis = nomorRekamMedis;
        this.namaLengkap = namaLengkap;
        this.tanggalLahir = tanggalLahir;
    }

    // Getter dan Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNomorRekamMedis() { return nomorRekamMedis; }
    public void setNomorRekamMedis(String nomorRekamMedis) { this.nomorRekamMedis = nomorRekamMedis; }
    public String getNamaLengkap() { return namaLengkap; }
    public void setNamaLengkap(String namaLengkap) { this.namaLengkap = namaLengkap; }
    public LocalDate getTanggalLahir() { return tanggalLahir; }
    public void setTanggalLahir(LocalDate tanggalLahir) { this.tanggalLahir = tanggalLahir; }
}