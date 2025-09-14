package com.example.controller;

import com.example.service.BukuService;
import com.example.model.Buku;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController /* spring : menandakan ini adalah rest controller (retrun data JSON, bukan HTML page) */


@RequestMapping("/api/buku") /* Base URL untuk semua endpoint di controller ini */

public class BukuController {

    private final BukuService bukuService;

    @Autowired
    public BukuController(BukuService bukuService){
        this.bukuService = bukuService;
    }

    /* GET /api/buku -> ambil semua buku  */
    @GetMapping
    public List<Buku> getAllBuku() {
        return bukuService.getAllBuku();
    }

    /* GET /api/buku/{id} -> Ambil buku by ID */
    @GetMapping("/{id}")
    public Optional<Buku> getBukuById(@PathVariable Long id){
        return bukuService.getBukuById(id);
    }

    /* POST /api/buku -> Buat buku baru */
    @PostMapping
    public Buku createBuku(@RequestBody Buku buku) {
        return bukuService.saveBuku(buku);
    }

    /* DELETE /api/buku/{id} -> Hapus buku by ID */
    @DeleteMapping("/{id}")
    public void deleteBuku(@PathVariable Long id) {
        bukuService.deleteBuku(id);
    }




}
