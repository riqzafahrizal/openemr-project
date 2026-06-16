package com.example.openemr.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "kunjungan_medis")
public class Kunjungan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pasien_id", nullable = false)
    private Pasien pasien;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tenaga_medis_id", nullable = false)
    private TenagaMedis tenagaMedis;

    private LocalDateTime waktuKunjungan;

    @Column(columnDefinition = "TEXT")
    private String statusTriase; // Misal: "Gawat Darurat", "Rawat Jalan"

    private String keluhanUtama;

    // Constructor Kosong
    public Kunjungan() {}

    // Getter dan Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Pasien getPasien() { return pasien; }
    public void setPasien(Pasien pasien) { this.pasien = pasien; }
    public TenagaMedis getTenagaMedis() { return tenagaMedis; }
    public void setTenagaMedis(TenagaMedis tenagaMedis) { this.tenagaMedis = tenagaMedis; }
    public LocalDateTime getWaktuKunjungan() { return waktuKunjungan; }
    public void setWaktuKunjungan(LocalDateTime waktuKunjungan) { this.waktuKunjungan = waktuKunjungan; }
    public String getStatusTriase() { return statusTriase; }
    public void setStatusTriase(String statusTriase) { this.statusTriase = statusTriase; }
    public String getKeluhanUtama() { return keluhanUtama; }
    public void setKeluhanUtama(String keluhanUtama) { this.keluhanUtama = keluhanUtama; }
}