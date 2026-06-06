package tugas;

//Nama : Mahfuzhatur Rahmi
//NPM : 2410010602

public class MainTugas {
    public static void main(String[] args) {

        // Poin 4: Array String untuk menyimpan nama mata kuliah (minimal 3)
        String[] mataKuliah = {"Pemrograman Berorientasi Objek", "Algoritma", "Basis Data"};
        System.out.println("== Mata Kuliah ==");
        for (int i = 0; i < mataKuliah.length; i++) {
            System.out.println((i + 1) + ". " + mataKuliah[i]);
        }

        System.out.println();

        // Membuat objek KelasKuliah
        KelasKuliah kelas = new KelasKuliah();

        // Menambah minimal 5 objek Mahasiswa
        kelas.tambahMahasiswa(new Mahasiswa("Fuzha", "2410001", 85));
        kelas.tambahMahasiswa(new Mahasiswa("Rahmi", "2410002", 55));
        kelas.tambahMahasiswa(new Mahasiswa("Fiara", "2410003", 90));
        kelas.tambahMahasiswa(new Mahasiswa("Kareena", "2410004", 45));
        kelas.tambahMahasiswa(new Mahasiswa("Fikri", "2410005", 70));

        // Menampilkan semua mahasiswa
        kelas.tampilkanSemua();

        System.out.println();

        // Poin 5: Menampilkan rata-rata dan jumlah lulus
        System.out.println("Rata-rata nilai : " + kelas.hitungRataRata());
        System.out.println("Jumlah lulus    : " + kelas.jumlahLulus() + " mahasiswa");

        System.out.println();

        // Poin 6: Menambah 1 mahasiswa baru lalu tampilkan jumlah terbaru
        System.out.println(">> Menambahkan mahasiswa baru...");
        kelas.tambahMahasiswa(new Mahasiswa("Fani", "2410006", 78));
        kelas.tampilkanSemua();

        System.out.println();
        System.out.println("Rata-rata nilai (terbaru) : " + kelas.hitungRataRata());
        System.out.println("Jumlah lulus (terbaru)    : " + kelas.jumlahLulus() + " mahasiswa");
    }
}