public class TelevisiModern extends Televisi {
    private String modusTampilan;
    private String dvd;

    public TelevisiModern(String mrk, int jumlahChannel) {
        super();
        this.merek = mrk;
        this.jumlahChannel = jumlahChannel;
        this.modusTampilan = "";
        this.dvd = "kosong";
    }

    public void gantiModusTampilan(String modus) {
        modusTampilan = modus;
    }

    public void mainkanDVD() {
        System.out.println("Sedang memainkan DVD: " + dvd);
    }

    public void masukkanDVD(String judulDVD) {
        dvd = judulDVD;
    }
}
