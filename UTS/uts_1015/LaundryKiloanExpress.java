/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uts_1015;

/**
 *
 * @author wafan
 */
public class LaundryKiloanExpress extends LayananLaundry {
    private double beratKg;
    private double biayaLayananExpress;
    private int estimasiJam;

    public LaundryKiloanExpress(
            Pelanggan pelanggan,
            double tarifPerKg,
            double beratKg,
            double biayaLayananExpress,
            int estimasiJam
    ) {
        super(pelanggan, tarifPerKg);
        setBeratKg(beratKg);
        setBiayaLayananExpress(biayaLayananExpress);
        setEstimasiJam(estimasiJam);
    }

    public double getBeratKg() {
        return beratKg;
    }

    public void setBeratKg(double beratKg) {
        if (beratKg <= 0) {
            throw new IllegalArgumentException("Berat cucian kiloan express harus lebih dari 0 kg.");
        }
        this.beratKg = beratKg;
    }

    public double getBiayaLayananExpress() {
        return biayaLayananExpress;
    }

    public void setBiayaLayananExpress(double biayaLayananExpress) {
        if (biayaLayananExpress < 0) {
            throw new IllegalArgumentException("Biaya layanan express tidak boleh negatif.");
        }
        this.biayaLayananExpress = biayaLayananExpress;
    }

    public int getEstimasiJam() {
        return estimasiJam;
    }

    public void setEstimasiJam(int estimasiJam) {
        if (estimasiJam <= 0) {
            throw new IllegalArgumentException("Estimasi jam harus lebih dari 0.");
        }
        this.estimasiJam = estimasiJam;
    }

    @Override
    public String getJenisLayanan() {
        return "Kiloan Express";
    }

    @Override
    public double hitungTotalBiaya() {
        return (getTarifDasar() * beratKg) + biayaLayananExpress;
    }

    @Override
    public String getEstimasiWaktu() {
        return estimasiJam + " jam";
    }
}