package com.example.service;

import com.example.model.Buku;
import com.example.repository.BukuRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BukuServiceTest {

    @Mock /* membuat mock atau dummy dari Buku repository */
    private BukuRepository bukuRepository;

    @InjectMocks /* Inject mock repository ke dalam BukuService yang akan di test */
    private BukuService bukuService;

    @Test
    void getAllBuku() {
        // 1. Setup - siapkan data dummy
        Buku buku1 = new Buku(1L, "Laskar Pelangi", "Andrea Hirata", 2005);
        Buku buku2 = new Buku(2L, "Hujan", "Tere Liye", 2014);

        List<Buku> dummyBukuList = Arrays.asList(buku1, buku2);

        /* menentukan prilaku mock object: "jika findAll() dipanggila return dummyBukuList" */
        when(bukuRepository.findAll()).thenReturn(dummyBukuList);

        /* Action - eksekusi method yang mau di test */
        List<Buku> result = bukuService.getAllBuku();

        /* Assert - verifikasi hasilnya */
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Laskar Pelangi", result.get(0).getJudul());

        /* verifikasi bahwa repository.findAll() dipanggil tepat 1 kali */
        verify(bukuRepository, times(1)).findAll();

    }

    @Test
    void getBukuById() {
    // Setup
        Long id = 1L;
        Buku dummyBuku = new Buku(id, "Laskar Pelangi", "Andrea Hirata", 2005);

        when(bukuRepository.findById(id)).thenReturn(Optional.of(dummyBuku));

        // Action
        Optional<Buku> result = bukuService.getBukuById(id);

        //Assert
        assertTrue(result.isPresent());
        assertEquals("Andrea Hirata", result.get().getPenulis());
        verify(bukuRepository, times(1)).findById(id);

    }


    @Test
    void testGetBukuById_NotFound(){
        // Setup
        Long id = 999L;
        when(bukuRepository.findById(id)).thenReturn(Optional.empty());

        //Action
        Optional<Buku> result = bukuService.getBukuById(id);

        //Assert
        assertFalse(result.isPresent());
        verify(bukuRepository, times(1)).findById(id);
    }


    @Test
    void saveBuku() {
        // Setup
        Buku newBuku = new Buku(null, "New Book", "New Author", 2023);
        Buku saveBuku = new Buku(1L, "New Book", "New Author", 2023);

        when(bukuRepository.save(newBuku)).thenReturn(saveBuku);

        //Action
        Buku result = bukuService.saveBuku(newBuku);

        //Assert
        assertNotNull(result.getId());
        assertEquals(1l, result.getId());
        verify(bukuRepository, times(1)).save(newBuku);

    }

    @Test
    void deleteBuku() {
        // Setup
        Long idToDelete = 1L;

        doNothing().when(bukuRepository).deleteById(idToDelete);

        // Action
        bukuService.deleteBuku(idToDelete);

        //Assert
        verify(bukuRepository, times(1)).deleteById(idToDelete);


    }
}