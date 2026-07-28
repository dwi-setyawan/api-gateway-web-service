package com.sikp.pemasukan_pengeluaran_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import com.sikp.pemasukan_pengeluaran_service.model.ModelPemasukanPengeluaran;

public interface RepositoryPemasukanPengeluaran
        extends CrudRepository<ModelPemasukanPengeluaran, Integer> {

    //cari berdasarkan tipe PEMASUKAN/PENGELUARAN
    @Query("SELECT t FROM ModelPemasukanPengeluaran t WHERE t.tipe = ?1")
    List<ModelPemasukanPengeluaran> findByTipe(String tipe);

    //laporan bulanan
    @Query("SELECT t FROM ModelPemasukanPengeluaran t WHERE t.tanggal LIKE %?1%")
    List<ModelPemasukanPengeluaran> findByBulan(String bulan);

    //cari berdasarkan hari spesifik (coba)
    @Query("SELECT t FROM ModelPemasukanPengeluaran t WHERE t.tanggal = ?1")
    List<ModelPemasukanPengeluaran> findByHari(String tanggal);

}