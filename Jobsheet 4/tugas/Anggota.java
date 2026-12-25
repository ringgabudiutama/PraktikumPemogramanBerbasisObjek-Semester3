package id.ac.polinema.relasiclass.tugas;

public class Anggota {
    private String nama;
    private KartuAnggota kartu;

    // COMPOSITION: KartuAnggota dibuat sendiri oleh Anggota (new di dalam constructor),
    // tidak ada parameter bertipe KartuAnggota dan tidak ada setKartu().
    public Anggota(String nama, String nomorKartu) {
        this.nama = nama;
        this.kartu = new KartuAnggota(nomorKartu, "31-12-2027");
    }

    public String getNama() {
        return nama;
    }

    public String info() {
        String info = "";
        info += "Nama: " + nama + "\n";
        info += kartu.info();
        return info;
    }
}
