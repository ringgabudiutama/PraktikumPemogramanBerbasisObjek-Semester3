package id.ac.polinema.relasiclass.tugas;

public class KartuAnggota {
    private String nomor;
    private String masaBerlaku;

    public KartuAnggota(String nomor, String masaBerlaku) {
        this.nomor = nomor;
        this.masaBerlaku = masaBerlaku;
    }

    public String getNomor() {
        return nomor;
    }

    public String getMasaBerlaku() {
        return masaBerlaku;
    }

    public String info() {
        return "No. Kartu: " + nomor + " (berlaku s.d. " + masaBerlaku + ")\n";
    }
}
