package com.example.openemr.repository;

import com.example.openemr.entity.Kunjungan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface KunjunganRepository extends JpaRepository<Kunjungan, Long> {
    // Custom query sesuai cetak biru dosen
    List<Kunjungan> findByPasienNomorRekamMedis(String nomorRekamMedis);
}