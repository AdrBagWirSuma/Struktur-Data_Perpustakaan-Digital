# Catatan Bagian Anggota 4 (Antrean dan Transaksi)

Seluruh file bagian Anggota 4 sudah **disesuaikan dengan `kontrak/` dan `entitas/` buatan Ketua** serta memenuhi batasan teknis proposal (I.S./F.S., `static class Node`, tanpa `break`/`return` di dalam perulangan, dan tanpa library struktur data bawaan Java).

---

## 1. Daftar File Bagian Anggota 4

| File | Keterangan |
|---|---|
| `adt/Queue.java` | Queue FIFO berbasis linked list (`head`/`tail`), `Node` `private static class`, `get(idx)` aman di luar batas |
| `repository/AntreanReservasi.java` | Adaptor `IAntrean` (`enqueue`, `dequeue`, `ambilPertama`) memakai `adt.Queue` |
| `service/ReservasiService.java` | Pendaftaran antrean reservasi dan melihat antrean terdepan |
| `service/PeminjamanService.java` | Transaksi pinjam, kembali, ajukan perpanjangan, cek stok/status buku, dan daftar pinjaman anggota |
| `service/Hasil.java` | Konstanta pesan hasil operasi (`Hasil.SUKSES`) |
| `cli/InputHelper.java` | Pembungkus `Scanner` untuk membaca teks dan validasi angka |
| `cli/Cetak.java` | Format tampilan daftar buku (termasuk status stok), pinjaman (termasuk denda), dan reservasi |
| `cli/MenuPeminjam.java` | Menu terminal untuk anggota (peminjam) |
| `cli/MenuPerpustakawan.java` | Menu terminal untuk perpustakawan (terhubung ke `VerifikasiService` Ketua) |
| `test/adt/QueueTest.java` | Tes unit ADT `Queue` (tanpa JUnit) |
| `test/service/TransaksiTest.java` | Tes unit transaksi `PeminjamanService` & `ReservasiService` (tanpa JUnit) |

---

## 2. Yang Masih Menunggu Bagian Kelompok Lain

Agar seluruh aplikasi bisa dikompilasi bersama dan semua fitur di proposal berjalan penuh, berikut daftar kebutuhan yang menunggu anggota lain:

### A. Menunggu Ketua (`kontrak/`, `Main.java`, `MenuUtama.java`, `DendaService`)
1. **Method hapus relasi pinjam di `IRepositoryAnggota`** (proposal 3.1: *"hapus relasi peminjaman tertentu"*):
   ```java
   /** I.S. relasi boleh tidak ada. F.S. relasi pinjam anggota-buku terhapus. */
   void hapusPinjam(String idAnggota, String kodeBuku);
   ```
   Tanpa method ini, setelah buku dikembalikan di `PeminjamanService.kembalikan()`, relasi pinjamannya masih tersimpan di repository sehingga tetap terhitung pada `hitungPinjam()` dan buku yang sama bisa dikembalikan ulang. Jika sudah ditambahkan ke kontrak, baris komentar di `PeminjamanService.kembalikan()` tinggal diaktifkan.
2. **Daftar anggota terlambat** (tugas Ketua di Bagian 5): membutuhkan method untuk mengambil seluruh relasi pinjaman (misalnya `Peminjaman[] semuaPinjam()` di `IRepositoryAnggota`). Setelah tersedia, pilihan laporan anggota terlambat di `MenuPerpustakawan` siap disambungkan.
3. **Merakit semua modul di `Main.java` dan menyambungkan `MenuUtama.java`** (Dependency Injection):
   ```java
   IAntrean antrean = new AntreanReservasi();
   PeminjamanService pinjam = new PeminjamanService(katalog, repoAnggota, antrean);
   ReservasiService reservasi = new ReservasiService(antrean, katalog, repoAnggota);
   VerifikasiService verifikasi = new VerifikasiService(repoAnggota, antrean);
   DendaService denda = new DendaService();
   InputHelper input = new InputHelper(scanner);

   MenuPeminjam menuPeminjam = new MenuPeminjam(input, pinjam, reservasi, denda);
   MenuPerpustakawan menuPustakawan = new MenuPerpustakawan(input, verifikasi, pinjam, reservasi, denda);
   // Di MenuUtama:
   // case "1" -> menuPeminjam.jalankan(hariIni);
   // case "2" -> menuPustakawan.jalankan(hariIni);
   ```
   > **Penting:** objek `antrean` yang sama harus diberikan ke `PeminjamanService`, `ReservasiService`, dan `VerifikasiService`.

### B. Menunggu Anggota 2 (`adt/MLL02`, `repository/AnggotaMLL`, sebagian `KatalogService`)
1. **Menyesuaikan `AnggotaMLL` dengan kontrak `IRepositoryAnggota` Ketua:**
   - `void hapus(String id)` (bukan `boolean`)
   - `void catatPinjam(Peminjaman pinjam)` (1 parameter `Peminjaman`)
   - Implementasi `cariPinjam(String idAnggota, String kodeBuku)` dan `hitungPinjam(String idAnggota)` (serta `hapusPinjam` bila sudah ditambahkan Ketua)
2. **Memperbaiki kendala `Keyed` dan konstruktor `Peminjaman` di `MLL02` / `SingleLinkedList` / `DoubleLinkedList`.**
3. **Fitur rekomendasi penulis yang sama & buku paling sering dipinjam (terfavorit)** di `service/KatalogService.java` (untuk disambungkan ke `MenuPeminjam` pilihan 6 dan `MenuPerpustakawan` pilihan 5).

### C. Menunggu Anggota 3 (`adt/BST`, `repository/KatalogBST`, sebagian `KatalogService`)
1. **Menghapus duplikasi isi file di `adt/BST.java`** (baris 255 ke bawah).
2. **Menyesuaikan `KatalogBST` dengan kontrak `IRepositoryBuku` dan `IStatistikKatalog` Ketua:**
   - `void tambah(Buku buku)` dan `void hapus(String kode)` (bukan `boolean`)
   - Nama method statistik: `jumlah()`, `min()`, `max()` (bukan `jumlahNode()`, `minimum()`, `maksimum()`)
3. **Fitur kelola buku (tambah, ubah, hapus), cari berdasarkan judul/penulis, dan statistik BST** di `service/KatalogService.java` (untuk disambungkan ke `MenuPeminjam` pilihan 6 dan `MenuPerpustakawan` pilihan 5).

---

## 3. Catatan Desain Antrean

- Antrean reservasi memakai satu antrean FIFO global sesuai kontrak `IAntrean` milik Ketua (`ambilPertama()` tanpa parameter).
- Jika anggota paling depan di antrean sedang menunggu buku X, anggota lain tidak dapat langsung meminjam buku X. Setelah perpustakawan menyetujui reservasi lewat `VerifikasiService.setujuiReservasi()`, buku langsung dipinjamkan lewat `PeminjamanService.pinjamDariReservasi()`.
- Keterbatasan desain FIFO global: jika anggota terdepan menunggu buku yang belum tersedia, anggota di belakangnya menunggu giliran sampai reservasi terdepan diproses (disetujui/ditolak) oleh perpustakawan.

---

## 4. Cara Kompilasi dan Menjalankan Tes Bagian Anggota 4

Jalankan dari folder root proyek (`Struktur-Data_Perpustakaan-Digital`) menggunakan PowerShell:

```powershell
$files = @(
  'Main.java',
  'adt\Queue.java',
  'entitas\*.java',
  'kontrak\*.java',
  'repository\AntreanReservasi.java',
  'service\*.java',
  'cli\*.java',
  'test\adt\QueueTest.java',
  'test\service\TransaksiTest.java'
) | ForEach-Object { Get-ChildItem $_ } | ForEach-Object { $_.FullName }

javac -encoding UTF-8 -d out $files
java -cp out test.adt.QueueTest
java -cp out test.service.TransaksiTest
```
