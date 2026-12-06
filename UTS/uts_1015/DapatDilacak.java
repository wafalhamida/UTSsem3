/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package uts_1015;

/**
 *
 * @author wafan
 */
public interface DapatDilacak {
    // Konstanta status standar agar konsisten di seluruh aplikasi
    String STATUS_MENUNGGU = "Menunggu Antrean";
    String STATUS_PROSES = "Sedang Diproses";
    String STATUS_SIAP = "Siap Diambil";
    String STATUS_SELESAI = "Selesai";

    // Memperbarui status pesanan (method berparameter)
    void perbaruiStatus(String statusBaru);

    // Maju otomatis ke tahap proses berikutnya (praktis untuk pemakaian harian)
    void lanjutTahapBerikutnya();

    // Menampilkan ringkasan status terkini
    String cekStatus();
}
