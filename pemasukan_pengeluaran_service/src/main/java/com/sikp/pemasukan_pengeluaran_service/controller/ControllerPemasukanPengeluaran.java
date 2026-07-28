package com.sikp.pemasukan_pengeluaran_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.sikp.pemasukan_pengeluaran_service.model.ModelPemasukanPengeluaran;
import com.sikp.pemasukan_pengeluaran_service.repository.RepositoryPemasukanPengeluaran;

@Controller
@RequestMapping(path = "/pemasukan-pengeluaran")
public class ControllerPemasukanPengeluaran {

    @Autowired
    private RepositoryPemasukanPengeluaran rpp;

    // SELECT ALL
    @GetMapping(path = "/getall")
    public @ResponseBody Iterable<ModelPemasukanPengeluaran> getAllPemasukanPengeluaran() {
        return rpp.findAll();
    }

    // INSERT lewat request param
    @PostMapping(path = "/add")
    public @ResponseBody String addNewPemasukanPengeluaran(
            @RequestParam Long jumlah,
            @RequestParam String tanggal,
            @RequestParam String tipe,
            @RequestParam String deskripsi,
            @RequestParam Integer kategoriId) {
        ModelPemasukanPengeluaran mpp = new ModelPemasukanPengeluaran();
        mpp.setJumlah(jumlah);
        mpp.setTanggal(tanggal);
        mpp.setTipe(tipe);
        mpp.setDeskripsi(deskripsi);
        mpp.setKategoriId(kategoriId);
        rpp.save(mpp);
        return "Transaksi berhasil ditambahkan";
    }

    // INSERT lewat request body (JSON)
    @PostMapping(path = "/add2")
    public @ResponseBody boolean addNewPemasukanPengeluaran2(
            @RequestBody ModelPemasukanPengeluaran mpp) {
        rpp.save(mpp);
        return true;
    }

    // DELETE
    @DeleteMapping(path = "/delete")
    public @ResponseBody boolean deletePemasukanPengeluaran(@RequestParam Integer id) {
        if (rpp.existsById(id)) {
            rpp.deleteById(id);
            return true;
        } else {
            return false;
        }
    }

    // UPDATE
    @PutMapping(path = "{id}/update")
    public @ResponseBody boolean updatePemasukanPengeluaran(
            @PathVariable Integer id,
            @RequestBody ModelPemasukanPengeluaran mpp) {
        if (rpp.existsById(id)) {
            ModelPemasukanPengeluaran mpp2 = new ModelPemasukanPengeluaran();
            mpp2.setId(id);
            mpp2.setJumlah(mpp.getJumlah());
            mpp2.setTanggal(mpp.getTanggal());
            mpp2.setTipe(mpp.getTipe());
            mpp2.setDeskripsi(mpp.getDeskripsi());
            mpp2.setKategoriId(mpp.getKategoriId());
            rpp.save(mpp2);
            return true;
        } else {
            return false;
        }
    }

    // filter berdasarkan tipe
    @GetMapping(path = "/findtipe")
    public @ResponseBody Iterable<ModelPemasukanPengeluaran> getByTipe(
            @RequestParam String tipe) {
        return rpp.findByTipe(tipe);
    }

    // laporan bulanan
    @GetMapping(path = "/findbulan")
    public @ResponseBody Iterable<ModelPemasukanPengeluaran> getByBulan(
            @RequestParam String bulan) {
        return rpp.findByBulan(bulan);
    }

    // cari berdasarkan hari spesifik (coba)
    @GetMapping(path = "/findhari")
    public @ResponseBody Iterable<ModelPemasukanPengeluaran> getByHari(
            @RequestParam String tanggal) {
        return rpp.findByHari(tanggal);
    }

}