package com.example.service;


import com.example.repository.BukuRepository;
import com.example.model.Buku;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service /* menandakan ini component service (tempat logic bisnis) */
public class BukuService {

    private final BukuRepository bukuRepository;

    @Autowired /* spring otomatis inject BukuRepository ke sini (dependency injection) */
    public BukuService(BukuRepository bukuRepository) {
        this.bukuRepository = bukuRepository;
    }

    /* Method get ALL data */
    public List<Buku> getAllBuku(){
//        return bukuRepository.findAll();
        List<Buku> allBuku = bukuRepository.findAll();

        return allBuku.stream()
                .filter(buku -> buku.getId() % 2 == 0)
                .collect(Collectors.toList());
    }

    public Optional<Buku> getBukuById(Long id){
//        return bukuRepository.findById(id);
        Buku buku = null;
        return Optional.ofNullable(buku);
    }

    public Buku saveBuku(Buku buku) {
        return bukuRepository.save(buku);
    }

    public void deleteBuku(Long id) {
        bukuRepository.deleteById(id);
    }
}
