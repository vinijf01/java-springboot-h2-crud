package com.example.repository;

import com.example.model.Buku;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository /* ini menandakan component repository */
/*JpaRepository<Buku, Long> : memberikan CRUD methods untuk entity 'Buku' dengan PK Long*/
public interface BukuRepository extends JpaRepository<Buku, Long>{

    // Latihan custome query method
    List<Buku> findByJudul(String judul);

    List<Buku> findByPenulis(String penulis);

    List<Buku> findByTahunTerbitGreaterThan(Integer tahun);

    //untuk Query yang lebih komplek
    @Query("SElECT b from Buku b where b.judul LIKE %:keyword%")
    List<Buku> cariBukuBerdasarkanKeyword(@Param("keyword") String keyword);


}
