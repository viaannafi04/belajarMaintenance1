/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package PraktikumPewarisanGolC;

/**
 *
 * @author USER
 */
public class Kendaraan {
    //properti
    protected String merk;
    protected int tahun;
    
    //konstruktoer
public Kendaraan(String merk, int tahun) {
    this.merk = merk;
    this.tahun = tahun;
}
    //metode utk menampilkan informasi kesehatan
public void infoKendaraan() {
    System.out.println("Merk Kendaraan: " + merk);
    System.out.println("Tahun Pembuatan: " + tahun);
}
}

