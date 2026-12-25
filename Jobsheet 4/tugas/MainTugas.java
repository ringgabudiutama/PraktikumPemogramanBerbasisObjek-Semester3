package id.ac.polinema.relasiclass.tugas;

public class MainTugas {
    public static void main(String[] args) {
        Buku b1 = new Buku("B001", "Laskar Pelangi", "Andrea Hirata");
        Buku b2 = new Buku("B002", "Bumi Manusia", "Pramoedya A. Toer");
        Buku b3 = new Buku("B003", "Negeri 5 Menara", "Ahmad Fuadi");

        Anggota anggota = new Anggota("Budi Santoso", "A-0012");

        Peminjaman pinjam = new Peminjaman("PJ-01", anggota, 2);
        pinjam.tambahBuku(b1);
        pinjam.tambahBuku(b2);
        pinjam.tambahBuku(b3);

        Petugas petugas = new Petugas("Rina");
        petugas.layani(pinjam);

        // Bukti Aggregation: objek Buku tetap ada walau Peminjaman dihapus
        pinjam = null;
        System.out.println("\nSetelah peminjaman dihapus, buku masih ada:");
        System.out.print(b1.info());
    }
}
