/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uts_1015;

/**
 *
 * @author wafan
 */
public class LaundryKiloanReguler extends LayananLaundry{
private double beratKg;
    private int estimasiHari;

    public LaundryKiloanReguler(Pelanggan pelanggan, double tarifPerKg, double beratKg, int estimasiHari) {
        super(pelanggan, tarifPerKg);
        setBeratKg(beratKg);
        setEstimasiHari(estimasiHari);
    }

    public double getBeratKg() {
        return beratKg;
    }

    public void setBeratKg(double beratKg) {
        if (beratKg <= 0) {
            throw new IllegalArgumentException("Berat cucian harus lebih dari 0 kg.");
        }
        this.beratKg = beratKg;
    }

    public int getEstimasiHari() {
        return estimasiHari;
    }

    public void setEstimasiHari(int estimasiHari) {
        if (estimasiHari < 1) {
            throw new IllegalArgumentException("Estimasi hari minimal 1 hari.");
        }
        this.estimasiHari = estimasiHari;
    }

    // Method berparameter untuk menambah berat cucian jika ada tambahan
    public void tambahBerat(double tambahanKg) {
        if (tambahanKg <= 0) {
            throw new IllegalArgumentException("Tambahan berat harus lebih dari 0 kg.");
        }
        setBeratKg(this.beratKg + tambahanKg);
    }

    @Override
    public String getJenisLayanan() {
        return "Kiloan Reguler";
    }

    @Override
    public double hitungTotalBiaya() {
        return getTarifDasar() * beratKg;
    }

    @Override
    public String getEstimasiWaktu() {
        return estimasiHari + " hari";
    }
    
}
