# `# Sistem Antrean & Layanan Laundry` 

```
Aplikasi berbasis konsol/terminal menggunakan bahasa pemrograman **Java**
(`package uts_1015`) untuk mengelola antrean pesanan laundry, pelacakan status
cucian, pembayaran, dan rekap pendapatan harian pada layanan kiloan maupun
satuan[cite: 1, 2, 4].
```

# `## Deskripsi Aplikasi` 

```
Aplikasi ini dirancang untuk membantu operasional usaha laundry sehari-hari
secara sederhana dan interaktif melalui menu terminal[cite: 1, 2]. Pengguna
dapat mencatat data pelanggan secara spontan (termasuk ID otomatis/manual, nama,
nomor HP opsional, dan tanggal masuk), memasukkan pesanan sesuai jenis layanan,
memperbarui tahap pengerjaan cucian, memproses pembayaran beserta kembalian,
serta melihat rekap antrean dan pendapatan[cite: 1, 2].
```

# `## Fitur Utama` 

```
* **Tambah Pesanan ke Antrean**: Mengisi data pelanggan secara spontan dan
memilih jenis layanan (**Kiloan Reguler**, **Kiloan Express**, atau **Satuan**)
dengan perhitungan biaya serta estimasi waktu otomatis[cite: 1, 2].
```

```
* **Lihat Daftar Antrean**: Menampilkan seluruh pesanan aktif lengkap dengan
kode antrean, nama pelanggan, jenis layanan, status proses, status pembayaran,
total biaya, dan estimasi waktu selesai[cite: 1, 2].
```

```
* **Lanjut Tahap Status Antrean**: Memajukan status pesanan secara berurutan
(`Menunggu Antrean` -> `Sedang Diproses` -> `Siap Diambil` -> `Selesai`)[cite:
1, 2].
```

```
* **Proses Pembayaran**: Memvalidasi nominal pembayaran terhadap total tagihan,
menandai status pelunasan, menghitung kembalian, dan memperbarui pendapatan
diterima[cite: 1, 2].
```

```
* **Rekap Pendapatan**: Menampilkan jumlah pesanan tercatat, pendapatan yang
sudah diterima, dan total nilai seluruh tagihan di antrean[cite: 1, 2].
```

# `## Penerapan Konsep PBO` 

```
* **Class dan Object**: Terdiri dari beberapa class yang saling berinteraksi
(`Pelanggan`, `DapatDilacak`, `LayananLaundry`, `LaundryKiloanReguler`,
`LaundryKiloanExpress`, `LaundrySatuan`, dan `SistemLaundry`) yang diinstansiasi
menjadi objek saat program berjalan[cite: 1].
* **Attribute dan Method**: Setiap class memiliki atribut untuk menyimpan
keadaan/data objek serta method (termasuk method berparameter seperti
`perbaruiKontak(String)`, `prosesPembayaran(double)`, `perbaruiStatus(String)`,
`tambahBerat(double)`, `tambahPesanan(LayananLaundry)`, dan
`cariPesanan(String)`)[cite: 1].
```

```
* **Encapsulation**: Atribut utama dibuat `private` dan diakses/diubah melalui
*getter* dan *setter* dengan validasi data (seperti nama tidak boleh kosong,
nomor HP opsional atau 8-15 digit angka, tarif/berat/jumlah positif, dan uang
bayar tidak boleh kurang dari total tagihan)[cite: 1].
```

```
* **Inheritance**: `LaundryKiloanReguler`, `LaundryKiloanExpress`, dan
`LaundrySatuan` mewarisi (`extends`) superclass `LayananLaundry` untuk berbagi
atribut dan perilaku dasar pesanan[cite: 1].
```

```
* **Abstraction**: `LayananLaundry` dideklarasikan sebagai `abstract class` yang
memiliki *abstract method* (`getJenisLayanan()`, `hitungTotalBiaya()`, dan
`getEstimasiWaktu()`) untuk diimplementasikan oleh tiap subclass[cite: 1].
* **Interface**: Interface `DapatDilacak` mendefinisikan konstanta status dan
kontrak method pelacakan (`perbaruiStatus`, `lanjutTahapBerikutnya`, dan
`cekStatus`) yang diimplementasikan (`implements`) oleh `LayananLaundry`[cite:
1].
```

```
* **Polymorphism**: Subclass meng-override method dari `LayananLaundry`, dan
objek-objeknya disimpan serta diproses melalui referensi bertipe
`LayananLaundry` (`List<LayananLaundry>`) sehingga menghasilkan perhitungan
biaya, estimasi waktu, dan tampilan status yang berbeda saat *runtime*[cite: 1].
```

# `## Struktur Proyek & Class Diagram (UML)` 

```
Struktur file utama dalam paket `uts_1015`[cite: 2, 4]:
```

```
* `DapatDilacak.java` — Interface kontrak pelacakan status pesanan[cite: 1].
```

- ``Pelanggan.java` — Class data pelanggan dan input spontan melalui` 

```
`Scanner`[cite: 1].
```

```
* `LayananLaundry.java` — Abstract class superclass pesanan yang
mengimplementasikan `DapatDilacak`[cite: 1].
```

```
* `LaundryKiloanReguler.java` — Subclass layanan kiloan reguler (`extends
LayananLaundry`)[cite: 1].
```

```
* `LaundryKiloanExpress.java` — Subclass layanan kiloan express (`extends
LayananLaundry`)[cite: 1].
```

```
* `LaundrySatuan.java` — Subclass layanan barang satuan (`extends
LayananLaundry`)[cite: 1].
```

```
* `SistemLaundry.java` — Class pengelola antrean dan *entry point* (`main`)
aplikasi konsol[cite: 1, 2].
```

