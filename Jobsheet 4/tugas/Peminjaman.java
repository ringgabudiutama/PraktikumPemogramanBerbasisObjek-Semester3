package id.ac.polinema.relasiclass.tugas;

public class Peminjaman {
    private String kode;
    private Anggota anggota;     // AGGREGATION (1): Anggota diterima dari luar
    private Buku[] daftarBuku;   // AGGREGATION (1..*): tiap Buku diterima dari luar
    private int jumlah;

    public Peminjaman(String kode, Anggota anggota, int maksBuku) {
        this.kode = kode;
        this.anggota = anggota;
        this.daftarBuku = new Buku[maksBuku]; // hanya membuat "slot", bukan objek Buku
        this.jumlah = 0;
    }

    public void tambahBuku(Buku buku) {
        if (jumlah >= daftarBuku.length) {
            System.out.println("Gagal menambah \"" + buku.getJudul()
                    + "\": batas maksimal " + daftarBuku.length + " buku.");
            return;
        }
        this.daftarBuku[jumlah] = buku;
        jumlah++;
    }

    public Anggota getAnggota() {
        return anggota;
    }

    public String info() {
        String info = "";
        info += "Kode Peminjaman: " + kode + "\n";
        info += anggota.info();
        info += "Buku dipinjam (" + jumlah + "):\n";
        for (int i = 0; i < jumlah; i++) {
            info += "  " + (i + 1) + ". " + daftarBuku[i].info();
        }
        return info;
    }
}
