package com.example.openemr.controller;

import com.example.openemr.entity.Pasien;
import com.example.openemr.repository.PasienRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pasien")
public class PasienController {

    @Autowired
    private PasienRepository pasienRepository;

    @GetMapping
    public List<Pasien> getAllPasien() {
        return pasienRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> createPasien(@RequestBody Pasien pasien) {
        try {
            Pasien savedPasien = pasienRepository.save(pasien);
            return ResponseEntity.ok(savedPasien);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Gagal menyimpan pendaftaran");
        }
    }
}