/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uts_1015;

/**
 *
 * @author wafan
 */
public class LaundrySatuan extends LayananLaundry {
    private int jumlahItem;
    private String jenisBarang;
    private double biayaPerawatanKhusus;

    public LaundrySatuan( Pelanggan pelanggan, double tarifPerItem, int jumlahItem, String jenisBarang, double biayaPerawatanKhusus
    ) {
        super(pelanggan, tarifPerItem);
        setJumlahItem(jumlahItem);
        setJenisBarang(jenisBarang);
        setBiayaPerawatanKhusus(biayaPerawatanKhusus);
    }

    public int getJumlahItem() {
        return jumlahItem;
    }

    public void setJumlahItem(int jumlahItem) {
        if (jumlahItem <= 0) {
            throw new IllegalArgumentException("Jumlah item satuan minimal 1.");
        }
        this.jumlahItem = jumlahItem;
    }

    public String getJenisBarang() {
        return jenisBarang;
    }

    public void setJenisBarang(String jenisBarang) {
        if (jenisBarang == null || jenisBarang.trim().isEmpty()) {
            throw new IllegalArgumentException("Jenis barang satuan tidak boleh kosong.");
        }
        this.jenisBarang = jenisBarang.trim();
    }

    public double getBiayaPerawatanKhusus() {
        return biayaPerawatanKhusus;
    }

    public void setBiayaPerawatanKhusus(double biayaPerawatanKhusus) {
        if (biayaPerawatanKhusus < 0) {
            throw new IllegalArgumentException("Biaya perawatan khusus tidak boleh negatif.");
        }
        this.biayaPerawatanKhusus = biayaPerawatanKhusus;
    }

    @Override
    public String getJenisLayanan() {
        return "Satuan (" + jenisBarang + ")";
    }

    @Override
    public double hitungTotalBiaya() {
        return (getTarifDasar() * jumlahItem) + biayaPerawatanKhusus;
    }

    @Override
    public String getEstimasiWaktu() {
        return "2 hari (perawatan satuan)";
    }
}
