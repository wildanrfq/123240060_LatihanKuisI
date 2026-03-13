package kopikita;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author wildanrfq
 */
public abstract class PesananKopi {
    private String namaKopi;
    private double hargaDasar = 15000;
    
    public PesananKopi(String namaKopi, double hargaDasar) throws DataPesananTidakValidException {    
        this.namaKopi = namaKopi;
        this.hargaDasar = hargaDasar;
    }
    
    public String getNamaKopi() {
        return namaKopi;
    }
    
    public double getHargaDasar() {
        return hargaDasar;
    }
    
    public abstract double hitungTotalHarga();
}

