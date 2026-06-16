package com.example.openemr.controller;

import com.example.openemr.entity.Pasien;
import com.example.openemr.repository.PasienRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pasien")
public class PasienController {

    @Autowired
    private PasienRepository pasienRepository;

    @GetMapping
    public List<Pasien> getSemuaPasien() {
        return pasienRepository.findAll();
    }

    @PostMapping
    public Pasien tambahPasien(@RequestBody Pasien pasien) {
        return pasienRepository.save(pasien);
    }
}