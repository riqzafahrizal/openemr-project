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
    private String nomorRekamMedis;

    private String namaLengkap;
    private LocalDate tanggalLahir;
    private String poliTujuan;
    private String dokterTersedia;
    private String jamPeriksa;

    // ----- TAMBAHAN VARIABEL ASURANSI BARU -----
    private String nomorAsuransi;
    private String namaAsuransi;
    private String kelasAsuransi;

    public Pasien() {}

    // ================= GETTER DAN SETTER =================
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNomorRekamMedis() { return nomorRekamMedis; }
    public void setNomorRekamMedis(String nomorRekamMedis) { this.nomorRekamMedis = nomorRekamMedis; }

    public String getNamaLengkap() { return namaLengkap; }
    public void setNamaLengkap(String namaLengkap) { this.namaLengkap = namaLengkap; }

    public LocalDate getTanggalLahir() { return tanggalLahir; }
    public void setTanggalLahir(LocalDate tanggalLahir) { this.tanggalLahir = tanggalLahir; }

    public String getPoliTujuan() { return poliTujuan; }
    public void setPoliTujuan(String poliTujuan) { this.poliTujuan = poliTujuan; }

    public String getDokterTersedia() { return dokterTersedia; }
    public void setDokterTersedia(String dokterTersedia) { this.dokterTersedia = dokterTersedia; }

    public String getJamPeriksa() { return jamPeriksa; }
    public void setJamPeriksa(String jamPeriksa) { this.jamPeriksa = jamPeriksa; }

    public String getNomorAsuransi() { return nomorAsuransi; }
    public void setNomorAsuransi(String nomorAsuransi) { this.nomorAsuransi = nomorAsuransi; }

    public String getNamaAsuransi() { return namaAsuransi; }
    public void setNamaAsuransi(String namaAsuransi) { this.namaAsuransi = namaAsuransi; }

    public String getKelasAsuransi() { return kelasAsuransi; }
    public void setKelasAsuransi(String kelasAsuransi) { this.kelasAsuransi = kelasAsuransi; }
}