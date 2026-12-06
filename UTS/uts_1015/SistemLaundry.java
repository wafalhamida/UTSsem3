/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uts_1015;

/**
 *
 * @author wafan
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemLaundry {
    private List<LayananLaundry> daftarAntrean;
    private double totalPendapatan;

    public SistemLaundry() {
        this.daftarAntrean = new ArrayList<>();
        this.totalPendapatan = 0;
    }

    public List<LayananLaundry> getDaftarAntrean() {
        return daftarAntrean;
    }

    public double getTotalPendapatan() {
        return totalPendapatan;
    }

    public void setTotalPendapatan(double totalPendapatan) {
        if (totalPendapatan < 0) {
            throw new IllegalArgumentException("Total pendapatan tidak boleh negatif.");
        }
        this.totalPendapatan = totalPendapatan;
    }

    // Method berparameter untuk menambahkan pesanan ke antrean
    public void tambahPesanan(LayananLaundry pesanan) {
        if (pesanan == null) {
            throw new IllegalArgumentException("Pesanan tidak boleh null.");
        }
        daftarAntrean.add(pesanan);
    }

    // Method berparameter untuk mencari pesanan berdasarkan kode antrean
    public LayananLaundry cariPesanan(String kodeAntrean) {
        if (kodeAntrean == null) {
            return null;
        }
        for (LayananLaundry item : daftarAntrean) {
            if (item.getKodeAntrean().equalsIgnoreCase(kodeAntrean.trim())) {
                return item;
            }
        }
        return null;
    }

    public void tampilkanAntrean() {
        if (daftarAntrean.isEmpty()) {
            System.out.println("Belum ada pesanan di dalam antrean.");
            return;
        }
        System.out.println("\n=== DAFTAR ANTREAN LAUNDRY ===");
        for (int i = 0; i < daftarAntrean.size(); i++) {
            LayananLaundry p = daftarAntrean.get(i);
            System.out.println((i + 1) + ". " + p.cekStatus() + " | Estimasi: " + p.getEstimasiWaktu());
        }
    }

    public void tampilkanRekapPendapatan() {
        double totalNilaiAntrean = 0;
        for (LayananLaundry p : daftarAntrean) {
            // Polymorphism: pemanggilan hitungTotalBiaya() sesuai tipe subclass saat runtime
            totalNilaiAntrean += p.hitungTotalBiaya();
        }
        System.out.println("\n=== REKAP PENDAPATAN & ANTREAN ===");
        System.out.println("Jumlah Pesanan Tercatat : " + daftarAntrean.size());
        System.out.println("Pendapatan Diterima     : Rp" + String.format("%,.0f", totalPendapatan));
        System.out.println("Total Nilai Tagihan     : Rp" + String.format("%,.0f", totalNilaiAntrean));
    }

    private void menuTambahPesanan(Scanner input) {
        Pelanggan pelanggan = new Pelanggan();
        pelanggan.inputDariScanner(input);

        System.out.println("\nPilih Jenis Layanan:");
        System.out.println("1. Kiloan Reguler");
        System.out.println("2. Kiloan Express");
        System.out.println("3. Satuan");
        System.out.print("Pilihan (1-3): ");
        String pilihan = input.nextLine().trim();

        while (true) {
            try {
                LayananLaundry pesananBaru;
                switch (pilihan) {
                    case "1":
                        double tarifReg = bacaDouble(input, "Tarif per kg : ");
                        double beratReg = bacaDouble(input, "Berat cucian (kg): ");
                        int hariReg = bacaInt(input, "Estimasi hari: ");
                        pesananBaru = new LaundryKiloanReguler(pelanggan, tarifReg, beratReg, hariReg);
                        break;
                    case "2":
                        double tarifExp = bacaDouble(input, "Tarif per kg : ");
                        double beratExp = bacaDouble(input, "Berat cucian (kg): ");
                        double biayaExp = bacaDouble(input, "Biaya layanan express : ");
                        int jamExp = bacaInt(input, "Estimasi (jam): ");
                        pesananBaru = new LaundryKiloanExpress(pelanggan, tarifExp, beratExp, biayaExp, jamExp);
                        break;
                    case "3":
                        String jenisBarang = bacaTeksTidakKosong(input, "Jenis barang ( Berat/ Ringan): ");
                        double tarifSat = bacaDouble(input, "Tarif per item : ");
                        int jumlahItem = bacaInt(input, "Jumlah item: ");
                        double biayaKhusus = bacaDouble(input, "Biaya perawatan khusus: ");
                        pesananBaru = new LaundrySatuan(pelanggan, tarifSat, jumlahItem, jenisBarang, biayaKhusus);
                        break;
                    default:
                        System.out.println("Pilihan jenis layanan tidak valid.");
                        return;
                }

                tambahPesanan(pesananBaru);
                System.out.println("Pesanan berhasil masuk antrean: " + pesananBaru.cekStatus());
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Input belum valid: " + e.getMessage() + " Silakan ulangi.\n");
            }
        }
    }

    private void menuUpdateStatus(Scanner input) {
        tampilkanAntrean();
        if (daftarAntrean.isEmpty()) {
            return;
        }
        System.out.print("Masukkan Kode Antrean (contoh ANT-001): ");
        String kode = input.nextLine().trim();
        LayananLaundry target = cariPesanan(kode);
        if (target == null) {
            System.out.println("Kode antrean tidak ditemukan.");
            return;
        }

        try {
            target.lanjutTahapBerikutnya();
            System.out.println("Status diperbarui -> " + target.cekStatus());
        } catch (IllegalStateException e) {
            System.out.println("Gagal memperbarui status: " + e.getMessage());
        }
    }

    private void menuPembayaran(Scanner input) {
        tampilkanAntrean();
        if (daftarAntrean.isEmpty()) {
            return;
        }
        System.out.print("Masukkan Kode Antrean yang dibayar (contoh ANT-001): ");
        String kode = input.nextLine().trim();
        LayananLaundry target = cariPesanan(kode);
        if (target == null) {
            System.out.println("Kode antrean tidak ditemukan.");
            return;
        }

        try {
            double bayar = bacaDouble(input, "Nominal uang bayar (Rp): ");
            double kembalian = target.prosesPembayaran(bayar);
            setTotalPendapatan(this.totalPendapatan + target.hitungTotalBiaya());
            System.out.println("Pembayaran berhasil! Kembalian: Rp" + String.format("%,.0f", kembalian));
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Pembayaran gagal: " + e.getMessage());
        }
    }

    private String bacaTeksTidakKosong(Scanner input, String label) {
        while (true) {
            System.out.print(label);
            String teks = input.nextLine().trim();
            if (!teks.isEmpty()) {
                return teks;
            }
            System.out.println("Input tidak boleh kosong. Silakan ulangi.");
        }
    }

    private double bacaDouble(Scanner input, String label) {
        while (true) {
            System.out.print(label);
            String raw = input.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(raw);
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang valid.");
            }
        }
    }

    private int bacaInt(Scanner input, String label) {
        while (true) {
            System.out.print(label);
            String raw = input.nextLine().trim();
            try {
                return Integer.parseInt(raw);
            } catch (NumberFormatException e) {
                System.out.println("Masukkan bilangan bulat yang valid.");
            }
        }
    }

    public static void main(String[] args) {
        SistemLaundry sistem = new SistemLaundry();
        Scanner input = new Scanner(System.in);

        boolean berjalan = true;
        while (berjalan) {
            System.out.println("\n=== SISTEM ANTREAN & LAYANAN LAUNDRY ===");
            System.out.println("1. Tambah Pesanan ke Antrean");
            System.out.println("2. Lihat Daftar Antrean");
            System.out.println("3. Lanjut Tahap Status Antrean");
            System.out.println("4. Proses Pembayaran");
            System.out.println("5. Rekap Pendapatan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            String menu = input.nextLine().trim();
            switch (menu) {
                case "1":
                    sistem.menuTambahPesanan(input);
                    break;
                case "2":
                    sistem.tampilkanAntrean();
                    break;
                case "3":
                    sistem.menuUpdateStatus(input);
                    break;
                case "4":
                    sistem.menuPembayaran(input);
                    break;
                case "5":
                    sistem.tampilkanRekapPendapatan();
                    break;
                case "0":
                    berjalan = false;
                    System.out.println("Terima kasih telah menggunakan Sistem Laundry.");
                    break;
                default:
                    System.out.println("Menu tidak dikenal, silakan pilih 0-5.");
                    break;
            }
        }
        input.close();
    }
}
