/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uts_1015;

/**
 *
 * @author wafan
 */
public abstract class LayananLaundry implements DapatDilacak {
    private static int counter = 1;

    private String kodeAntrean;
    private Pelanggan pelanggan;
    private double tarifDasar;
    private String statusAntrean;
    private boolean sudahDibayar;

    public LayananLaundry(Pelanggan pelanggan, double tarifDasar) {
        this.kodeAntrean = String.format("ANT-%03d", counter++);
        setPelanggan(pelanggan);
        setTarifDasar(tarifDasar);
        this.statusAntrean = STATUS_MENUNGGU;
        this.sudahDibayar = false;
    }

    public String getKodeAntrean() {
        return kodeAntrean;
    }

    public Pelanggan getPelanggan() {
        return pelanggan;
    }

    public void setPelanggan(Pelanggan pelanggan) {
        if (pelanggan == null) {
            throw new IllegalArgumentException("Pelanggan tidak boleh kosong.");
        }
        this.pelanggan = pelanggan;
    }

    public double getTarifDasar() {
        return tarifDasar;
    }

    public void setTarifDasar(double tarifDasar) {
        if (tarifDasar <= 0) {
            throw new IllegalArgumentException("Tarif dasar harus lebih dari 0.");
        }
        this.tarifDasar = tarifDasar;
    }

    public String getStatusAntrean() {
        return statusAntrean;
    }

    public boolean isSudahDibayar() {
        return sudahDibayar;
    }

    // Method berparameter untuk proses pembayaran & kembalian
    public double prosesPembayaran(double jumlahBayar) {
        double total = hitungTotalBiaya();
        if (sudahDibayar) {
            throw new IllegalStateException("Pesanan sudah dibayar.");
        }
        if (jumlahBayar <= 0 || jumlahBayar < total) {
            throw new IllegalArgumentException("Uang bayar kurang dari total tagihan.");
        }
        this.sudahDibayar = true;
        return jumlahBayar - total;
    }

    @Override
    public void perbaruiStatus(String statusBaru) {
        if (statusBaru == null || statusBaru.trim().isEmpty()) {
            throw new IllegalArgumentException("Status tidak boleh kosong.");
        }
        this.statusAntrean = statusBaru.trim();
    }

    @Override
    public void lanjutTahapBerikutnya() {
        if (STATUS_MENUNGGU.equals(statusAntrean)) {
            statusAntrean = STATUS_PROSES;
        } else if (STATUS_PROSES.equals(statusAntrean)) {
            statusAntrean = STATUS_SIAP;
        } else if (STATUS_SIAP.equals(statusAntrean)) {
            statusAntrean = STATUS_SELESAI;
        } else {
            throw new IllegalStateException("Pesanan sudah selesai.");
        }
    }

    @Override
    public String cekStatus() {
        String bayar = sudahDibayar ? "Lunas" : "Belum Bayar";
        return kodeAntrean + " | " + pelanggan.getNama() + " | " + getJenisLayanan()
                + " | " + statusAntrean + " | " + bayar + " | Rp" + String.format("%,.0f", hitungTotalBiaya());
    }

    public abstract String getJenisLayanan();
    public abstract double hitungTotalBiaya();
    public abstract String getEstimasiWaktu();
}
    

