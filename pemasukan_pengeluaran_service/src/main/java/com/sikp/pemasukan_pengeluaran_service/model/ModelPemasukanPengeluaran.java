package com.sikp.pemasukan_pengeluaran_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ModelPemasukanPengeluaran {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private Long jumlah;
    private String tanggal;
    private String tipe;
    private String deskripsi;
    private Integer kategoriId;

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }

    public Long getJumlah() {
        return jumlah;
    }
    public void setJumlah(Long jumlah) {
        this.jumlah = jumlah;
    }

    public String getTanggal() {
        return tanggal;
    }
    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public String getTipe() {
        return tipe;
    }
    public void setTipe(String tipe) {
        this.tipe = tipe;
    }

    public String getDeskripsi() {
        return deskripsi;
    }
    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public Integer getKategoriId() {
        return kategoriId;
    }
    public void setKategoriId(Integer kategoriId) {
        this.kategoriId = kategoriId;
    }

}
