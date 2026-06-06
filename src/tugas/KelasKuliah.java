package tugas;

import java.util.ArrayList;

public class KelasKuliah {
    // ArrayList menampung objek Mahasiswa
    private ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<>();

    // Menambah mahasiswa ke daftar
    public void tambahMahasiswa(Mahasiswa m) {
        daftarMahasiswa.add(m);
    }

    // Menghitung rata-rata nilai seluruh mahasiswa
    public double hitungRataRata() {
        if (daftarMahasiswa.isEmpty()) {
            return 0;
        }
        double total = 0;
        for (Mahasiswa m : daftarMahasiswa) {
            total += m.getNilai();
        }
        return total / daftarMahasiswa.size();
    }

    // Menghitung jumlah mahasiswa yang lulus
    public int jumlahLulus() {
        int lulus = 0;
        for (Mahasiswa m : daftarMahasiswa) {
            if (m.lulus()) {
                lulus++;
            }
        }
        return lulus;
    }

    // Menampilkan seluruh mahasiswa beserta statusnya
    public void tampilkanSemua() {
        System.out.println("== Daftar Mahasiswa ==");
        for (int i = 0; i < daftarMahasiswa.size(); i++) {
            Mahasiswa m = daftarMahasiswa.get(i);
            String status = m.lulus() ? "LULUS" : "TIDAK LULUS";
            System.out.println((i + 1) + ". " + m.getNama() +
                    " | NPM: " + m.getNpm() +
                    " | Nilai: " + m.getNilai() +
                    " | Status: " + status);
        }
        System.out.println("Total mahasiswa: " + daftarMahasiswa.size());
    }
}