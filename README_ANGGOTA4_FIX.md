# Catatan Bagian Anggota 4 (Antrean dan Transaksi)

Catatan ini berisi bagian yang dikerjakan Anggota 4, dan apa yang dibutuhkan dari bagian lain agar kode bisa dikompilasi dan berjalan. Tolong dicek sebelum digabung.

## 1. Bagian yang dikerjakan Anggota 4

| File | Isi |
|---|---|
| `adt/Queue.java` | Queue FIFO dengan head dan tail, data disimpan sebagai `Object` |
| `repository/AntreanReservasi.java` | Adaptor `IAntrean` yang memakai `adt.Queue` |
| `service/ReservasiService.java` | Antrean reservasi dan daftar reservasi yang disetujui. Memuat interface kecil `Aturan` |
| `service/PeminjamanService.java` | Pinjam, kembali, dan ajukan perpanjangan |
| `cli/MenuPeminjam.java` | Menu anggota |
| `cli/MenuPerpustakawan.java` | Menu perpustakawan |
| `test/adt/QueueTest.java` | Tes unit antrean, tanpa JUnit |

## 2. Yang dibutuhkan dari teman Anda

### `kontrak/IAntrean.java`

Method ini harus ada dengan tanda tangan persis seperti di bawah:

```java
package kontrak;

import entitas.Reservasi;

public interface IAntrean {
    void enqueue(Reservasi r);
    Reservasi dequeue();
    boolean isEmpty();
    Reservasi ambilPertama(String kodeBuku);
    int jumlahUntukBuku(String kodeBuku);
}
```

### `entitas/Reservasi.java`

- Constructor `Reservasi(String idAnggota, String kodeBuku, int hariDaftar)`
- Method `getIdAnggota()` dan `getKodeBuku()`
- Method `getHariDaftar()` (belum dipakai sekarang, tapi sebaiknya ada)
- Method `toString()` (opsional)

Jika nama atau tanda tangan di atas berubah, kabari Anggota 4 sebelum mengubah kontrak. Penyesuaian sebaiknya dilakukan di `repository/AntreanReservasi.java`.

## 3. Yang dibutuhkan dari bagian lain

Daftar ini adalah method yang dipanggil langsung oleh kode Anggota 4. Jika salah satunya belum ada atau namanya berbeda, javac akan error.

**`entitas/Anggota`**
- `getNama()`, `getJenis()`, `getMaksPinjam()`, `getLamaPinjam()`

**`entitas/Buku`**
- `getKode()`, `getJudul()`, `getFrekuensi()`, `getTersedia()`, `pinjamSatu()`, `kembalikanSatu()`

**`entitas/Peminjaman`**
- Constructor `Peminjaman(Anggota a, Buku b, int tglPinjam, int tglJatuhTempo)`
- `isAktif()`, `tandaiKembali(int)`, `getBuku()`, `getTglJatuhTempo()`, `getTglDikembalikan()`
- `getStatusPerpanjangan()`, `setStatusPerpanjangan(String)`
- Konstanta `PERP_NONE`, `PERP_MENUNGGU`
- `toString()` (dipakai saat menampilkan daftar perpanjangan)

**`kontrak/IRepositoryBuku`**
- `cari(String kode)`

**`kontrak/IRepositoryAnggota`**
- `cari(String id)`
- `catatPinjam(Peminjaman p)`
- `cariPinjamanAktif(String idAnggota, String kodeBuku)`
- `pinjamanAnggota(String idAnggota)`
- `semuaPinjaman()`

**`adt/SingleLinkedList`** (milik Anggota 2)
- `addLast(T)`, `get(int)`, `size()`, `isEmpty()`, `remove(T)`

**`service/Hasil`** (milik Ketua)
- Konstanta `SUKSES`

**`service/KatalogService`** (milik Anggota 3)
- `cari(String kata)`, `rekomendasiPenulis(String kode)`, `bukuTerfavorit()`
- `tambahBuku(...)`, `ubahBuku(...)`, `hapusBuku(String kode)`
- `jumlah()`, `tinggi()`, `semua()`, `preOrder()`, `postOrder()`

**`service/DendaService`** (milik Ketua)
- `hitungDenda(Peminjaman p, int hariIni)`

**`service/VerifikasiService`** (milik Ketua)
- `perpanjanganMenunggu()`, `setujuiPerpanjangan(Peminjaman p)`, `tolakPerpanjangan(Peminjaman p)`, `setujuiReservasi(String kodeBuku)`

**`cli/InputHelper`, `cli/Cetak`** (milik Ketua)
- `InputHelper`: `baca(String)`, `bacaAngka(String, int, int)`
- `Cetak`: `daftarBuku(...)`, `daftarPinjaman(...)`

## 4. Catatan kesepakatan

- **`daftarTerlambat`** masih ada di `PeminjamanService` karena menu perpustakawan nomor 6 memanggilnya. Rencananya dipindah ke `DendaService` oleh Ketua. Jika sudah dipindah, ubah pemanggilan di `MenuPerpustakawan` dan hapus method dari `PeminjamanService`.
- **`ReservasiService.Aturan`** adalah interface kecil yang didefinisikan di dalam `ReservasiService.java`. Tidak perlu file tambahan di `kontrak/`.
- **`IAntrean`** mencampur operasi antrean umum (`enqueue`, `dequeue`) dengan operasi khusus buku (`ambilPertama`, `jumlahUntukBuku`). Ini sudah dicatat sebagai keterbatasan dan belum perlu diubah selama kode sudah berjalan.
- **Penamaan package tes:** `test/adt/QueueTest.java` memakai `package test.adt;`. Gunakan cara yang sama untuk tes lain, termasuk `BSTTest.java`.

## 5. Cara cek kompilasi

Dari folder `PeminjamanPerpustakaan/`:

```
javac -d out $(find . -name "*.java")
```

Windows (Command Prompt):

```
dir /s /b *.java > sources.txt
javac -d out @sources.txt
```

Jika ada error dari file yang bukan bagian Anggota 4, cek dulu apakah file tersebut sudah ada dan sesuai dengan daftar di atas.
