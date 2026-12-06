/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uts_1015;

/**
 *
 * @author wafan
 */
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Pelanggan {
    private static int counterPelanggan = 1;

    private String idPelanggan;
    private String nama;
    private String noHp;
    private LocalDate tanggalMasuk;

    private static final DateTimeFormatter FORMAT_ISO = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final DateTimeFormatter FORMAT_TAMPIL = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    // Constructor kosong: tanggal masuk otomatis hari ini, siap diisi spontan lewat Scanner
    public Pelanggan() {
        this.idPelanggan = generateIdOtomatis();
        this.noHp = "-";
        this.tanggalMasuk = LocalDate.now();
    }

    // Constructor dengan ID otomatis & tanggal masuk hari ini
    public Pelanggan(String nama, String noHp) {
        this.idPelanggan = generateIdOtomatis();
        setNama(nama);
        setNoHp(noHp);
        this.tanggalMasuk = LocalDate.now();
    }

    // Constructor lengkap dengan ID manual & tanggal masuk
    public Pelanggan(String idPelanggan, String nama, String noHp, LocalDate tanggalMasuk) {
        setIdPelanggan(idPelanggan);
        setNama(nama);
        setNoHp(noHp);
        setTanggalMasuk(tanggalMasuk);
    }

    private static String generateIdOtomatis() {
        String id = String.format("PLG-%03d", counterPelanggan);
        counterPelanggan++;
        return id;
    }

    // Mengisi data pelanggan secara spontan dari terminal/console
    public void inputDariScanner(Scanner input) {
        LocalDate tanggalDefault = (this.tanggalMasuk != null) ? this.tanggalMasuk : LocalDate.now();

        while (true) {
            try {
                System.out.print("ID Pelanggan [" + this.idPelanggan + "] ");
                String inputId = input.nextLine().trim();
                if (!inputId.isEmpty()) {
                    setIdPelanggan(inputId);
                }

                System.out.print("Nama Pelanggan : ");
                setNama(input.nextLine());

                System.out.print("Nomor HP : ");
                setNoHp(input.nextLine());

                System.out.print("Tanggal Masuk [" + tanggalDefault.format(FORMAT_TAMPIL) + "] ");
                String inputTanggal = input.nextLine().trim();
                if (inputTanggal.isEmpty()) {
                    setTanggalMasuk(tanggalDefault);
                } else {
                    setTanggalMasuk(parseTanggal(inputTanggal));
                }

                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Input belum valid: " + e.getMessage() + " Silakan ulangi.\n");
            }
        }
    }

    // Method bantu untuk membaca tanggal format dd-MM-yyyy, dd/MM/yyyy, atau yyyy-MM-dd
    private LocalDate parseTanggal(String teksTanggal) {
        String dibersihkan = teksTanggal.trim().replace('/', '-');
        try {
            if (dibersihkan.matches("\\d{4}-\\d{2}-\\d{2}")) {
                return LocalDate.parse(dibersihkan, FORMAT_ISO);
            }
            if (dibersihkan.matches("\\d{2}-\\d{2}-\\d{4}")) {
                return LocalDate.parse(dibersihkan, FORMAT_TAMPIL);
            }
            throw new IllegalArgumentException("Format tanggal harus dd-MM-yyyy atau yyyy-MM-dd.");
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Tanggal tidak valid atau tidak ada di kalender.");
        }
    }

    public String getIdPelanggan() {
        return idPelanggan;
    }

    public void setIdPelanggan(String idPelanggan) {
        if (idPelanggan == null || idPelanggan.trim().isEmpty()) {
            throw new IllegalArgumentException("ID pelanggan tidak boleh kosong.");
        }
        this.idPelanggan = idPelanggan.trim().toUpperCase();
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama pelanggan tidak boleh kosong.");
        }
        this.nama = nama.trim();
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        if (noHp == null || noHp.trim().isEmpty()) {
            this.noHp = "-";
            return;
        }

        String bersih = noHp.replaceAll("[\\s-]", "");
        if (!bersih.matches("\\d{8,15}")) {
            throw new IllegalArgumentException("Nomor HP harus berupa 8 sampai 15 digit angka.");
        }
        this.noHp = bersih;
    }

    public LocalDate getTanggalMasuk() {
        return tanggalMasuk;
    }

    public void setTanggalMasuk(LocalDate tanggalMasuk) {
        if (tanggalMasuk == null) {
            throw new IllegalArgumentException("Tanggal masuk tidak boleh kosong.");
        }
        this.tanggalMasuk = tanggalMasuk;
    }

    // Method berparameter untuk memperbarui nomor HP
    public void perbaruiKontak(String noHpBaru) {
        setNoHp(noHpBaru);
    }

    // Method berparameter untuk memperbarui tanggal masuk
    public void perbaruiTanggalMasuk(LocalDate tanggalBaru) {
        setTanggalMasuk(tanggalBaru);
    }

    public String getInfoRingkas() {
        String tgl = (tanggalMasuk != null) ? tanggalMasuk.format(FORMAT_TAMPIL) : "-";
        return nama + " (" + idPelanggan + ") - HP: " + noHp + " | Masuk: " + tgl;
    }
}

