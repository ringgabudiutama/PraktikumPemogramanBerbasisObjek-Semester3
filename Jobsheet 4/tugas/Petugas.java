package id.ac.polinema.relasiclass.tugas;

public class Petugas {
    private String nama;

    public Petugas(String nama) {
        this.nama = nama;
    }

    // DEPENDENCY: Peminjaman hanya lewat parameter, tidak disimpan sebagai atribut.
    public void layani(Peminjaman peminjaman) {
        System.out.println("Petugas " + nama + " memproses peminjaman...");
        System.out.print(peminjaman.info());
        System.out.println("Peminjaman atas nama " + peminjaman.getAnggota().getNama() + " selesai.");
    }
}
