package com.sikp.target_tabungan.controller;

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

//import model dan repository
import com.sikp.target_tabungan.model.ModelTargetTabungan;
import com.sikp.target_tabungan.repository.RepositoryTargetTabungan;

@Controller
@RequestMapping("/target-tabungan")
public class ControllerTargetTabungan {

    @Autowired
    private RepositoryTargetTabungan rtt;

    // SELEC ALL
    @GetMapping("/getall")
    public @ResponseBody Iterable<ModelTargetTabungan> getAllTargetTabungan() {
        return rtt.findAll();
    }

    // INSERT lewat request param
    @PostMapping("/add")
    public @ResponseBody String addNewTargetTabungan(
            @RequestParam String id,
            @RequestParam String namaTarget,
            @RequestParam Long jumlahTarget,
            @RequestParam String tanggalTarget,
            @RequestParam String jumlahTerkumpul) {
        ModelTargetTabungan mtt = new ModelTargetTabungan();
        mtt.setId(id);
        mtt.setNamaTarget(namaTarget);
        mtt.setJumlahTarget(jumlahTarget);
        mtt.setTanggalTarget(tanggalTarget);
        mtt.setJumlahTerkumpul(jumlahTerkumpul);
        rtt.save(mtt);
        return "Target tabungan berhasil ditambahkan";
    }

    // INSERT lewat request body (JSON)
    @PostMapping("/add2")
    public @ResponseBody boolean addNewTargetTabungan2(
            @RequestBody ModelTargetTabungan mtt) {
        rtt.save(mtt);
        return true;
    }

    // DELETE
    @DeleteMapping("/delete")
    public @ResponseBody boolean deleteTargetTabungan(@RequestParam String id) {
        if (rtt.existsById(id)) {
            rtt.deleteById(id);
            return true;
        }
        return false;
    }

    // UPDATE
    @PutMapping("/{id}/update")
    public @ResponseBody boolean updateTargetTabungan(
            @PathVariable String id,
            @RequestBody ModelTargetTabungan mtt) {
        if (rtt.existsById(id)) {
            ModelTargetTabungan mtt2 = new ModelTargetTabungan();
            mtt2.setId(id);
            mtt2.setNamaTarget(mtt.getNamaTarget());
            mtt2.setJumlahTarget(mtt.getJumlahTarget());
            mtt2.setTanggalTarget(mtt.getTanggalTarget());
            mtt2.setJumlahTerkumpul(mtt.getJumlahTerkumpul());
            rtt.save(mtt2);
            return true;
        } else {
            return false;
        }
    }

}
