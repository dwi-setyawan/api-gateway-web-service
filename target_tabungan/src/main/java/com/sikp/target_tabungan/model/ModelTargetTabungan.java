package com.sikp.target_tabungan.model;

import org.springframework.data.annotation.Id;

public class ModelTargetTabungan {
    @Id

    private String id;
    private String namaTarget;
    private Long jumlahTarget;
    private String tanggalTarget;
    private String jumlahTerkumpul;

    public String getId() { 
        return this.id; 
    }
    public void setId(String id) { 
        this.id = id; 
    }

    public String getNamaTarget() { 
        return this.namaTarget; 
    }
    public void setNamaTarget(String namaTarget) { 
        this.namaTarget = namaTarget; 
    }

    public Long getJumlahTarget() { 
        return this.jumlahTarget; 
    }
    public void setJumlahTarget(Long jumlahTarget) { 
        this.jumlahTarget = jumlahTarget; 
    }

    public String getTanggalTarget() { 
        return this.tanggalTarget; 
    }
    public void setTanggalTarget(String tanggalTarget) { 
        this.tanggalTarget = tanggalTarget; 
    }

    public String getJumlahTerkumpul() { 
        return this.jumlahTerkumpul; 
    }
    public void setJumlahTerkumpul(String jumlahTerkumpul) { 
        this.jumlahTerkumpul = jumlahTerkumpul; 
    }
    
}
