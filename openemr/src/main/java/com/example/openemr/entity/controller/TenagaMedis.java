package com.example.openemr.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tenaga_medis")
public class TenagaMedis {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nama;
    private String peran; // "DOKTER UMUM", "DOKTER SPESIALIS", atau "PERAWAT"
    private String nomorIzinPraktek;

    // Constructor Kosong
    public TenagaMedis() {}

    // Getter dan Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getPeran() { return peran; }
    public void setPeran(String peran) { this.peran = peran; }
    public String getNomorIzinPraktek() { return nomorIzinPraktek; }
    public void setNomorIzinPraktek(String nomorIzinPraktek) { this.nomorIzinPraktek = nomorIzinPraktek; }
}