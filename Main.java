import adt.MLL02;
import cli.InputHelper;
import cli.MenuPeminjam;
import cli.MenuPerpustakawan;
import cli.MenuUtama;
import entitas.AnggotaPremium;
import entitas.AnggotaUmum;
import entitas.Buku;
import java.util.Scanner;
import kontrak.IAntrean;
import kontrak.IRepositoryAnggota;
import kontrak.IRepositoryBuku;
import repository.AnggotaMLL;
import repository.AntreanReservasi;
import repository.KatalogBST;
import service.DendaService;
import service.KatalogService;
import service.PeminjamanService;
import service.ReservasiService;
import service.VerifikasiService;

// Titik masuk program. Semua objek dirakit di sini (dependency injection).
public class Main {
    /** I.S. program belum jalan. F.S. repository, service, dan menu dirakit lalu dijalankan sampai keluar. */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InputHelper input = new InputHelper(scanner);

        KatalogBST katalog = new KatalogBST();
        IRepositoryAnggota repoAnggota = new AnggotaMLL(new MLL02());
        IAntrean antrean = new AntreanReservasi();

        isiDataAwal(katalog, repoAnggota);

        PeminjamanService peminjaman = new PeminjamanService(katalog, repoAnggota, antrean);
        ReservasiService reservasi = new ReservasiService(antrean, katalog, repoAnggota);
        VerifikasiService verifikasi = new VerifikasiService(repoAnggota, antrean);
        DendaService denda = new DendaService(repoAnggota);
        KatalogService katalogService = new KatalogService(katalog, repoAnggota);

        MenuPeminjam menuPeminjam = new MenuPeminjam(
                input, peminjaman, reservasi, denda, katalogService, katalog);
        MenuPerpustakawan menuPerpustakawan = new MenuPerpustakawan(
                input, verifikasi, peminjaman, reservasi, denda, katalogService, katalog);
        MenuUtama menu = new MenuUtama(scanner, menuPeminjam, menuPerpustakawan);

        System.out.println("Data awal siap -> Anggota: A001 (Sari/Umum), A002 (Budi/Premium), A003 (Cici/Umum)");
        menu.jalankan();
    }

    /** I.S. katalog dan repoAnggota terdefinisi. F.S. data contoh buku dan anggota tersimpan. */
    private static void isiDataAwal(IRepositoryBuku katalog, IRepositoryAnggota repoAnggota) {
        katalog.tambah(new Buku("B003", "Basis Data", "Elmasri", 3));
        katalog.tambah(new Buku("B001", "Struktur Data", "Rinaldi Munir", 2));
        katalog.tambah(new Buku("B005", "Matematika Diskrit", "Rinaldi Munir", 2));
        katalog.tambah(new Buku("B002", "Algoritma Pemrograman", "Rinaldi Munir", 1));
        katalog.tambah(new Buku("B004", "Clean Code", "Robert Martin", 2));

        repoAnggota.tambah(new AnggotaUmum("A001", "Sari"));
        repoAnggota.tambah(new AnggotaPremium("A002", "Budi"));
        repoAnggota.tambah(new AnggotaUmum("A003", "Cici"));
    }
}
