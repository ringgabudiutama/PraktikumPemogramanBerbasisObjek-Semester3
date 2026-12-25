package id.ac.polinema.relasiclass.tugas;

public class Buku {
    private String kode;
    private String judul;
    private String penulis;

    public Buku(String kode, String judul, String penulis) {
        this.kode = kode;
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getKode() {
        return kode;
    }

    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public String info() {
        return "[" + kode + "] " + judul + " - " + penulis + "\n";
    }
}
