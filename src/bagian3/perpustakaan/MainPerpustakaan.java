package bagian3.perpustakaan;

public class MainPerpustakaan {
    public static void main(String[] args) {
        // Membuat objek pengelola
        Perpustakaan perpus = new Perpustakaan();

        // Membuat objek Buku lalu memasukkannya ke koleksi
        // Constructor sekarang butuh 3 parameter: judul, penulis, tahunTerbit
        perpus.tambahBuku(new Buku("Laskar Pelangi", "Andrea Hirata", 2005));
        perpus.tambahBuku(new Buku("Bumi Manusia", "Pramoedya", 1980));
        perpus.tambahBuku(new Buku("Negeri 5 Menara", "Ahmad Fuadi", 2009));
        perpus.tambahBuku(new Buku("Sang Pemimpi", "Andrea Hirata", 2006)); // BARU

        perpus.tampilkanKoleksi();

        System.out.println();
        perpus.pinjamBuku("Bumi Manusia");
        perpus.pinjamBuku("Bumi Manusia"); // coba pinjam kedua kali

        System.out.println();

        // Uji kembalikanBuku (BARU - nomor 1)
        perpus.kembalikanBuku("Bumi Manusia");
        perpus.kembalikanBuku("Bumi Manusia"); // coba kembalikan lagi

        System.out.println();

        // Uji cariPenulis (BARU - nomor 3)
        perpus.cariPenulis("Andrea Hirata");

        System.out.println();
        perpus.tampilkanKoleksi();
        System.out.println("Buku tersedia: " + perpus.jumlahTersedia());
    }
}