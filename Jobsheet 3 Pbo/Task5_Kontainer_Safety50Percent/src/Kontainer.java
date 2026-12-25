public class Kontainer {
    private String nomorResi;
    private String namaPemilik;
    private double kapasitasMaksimal;
    private double beratMuatanSaatIni;

    public Kontainer(String nomorResi, String namaPemilik, double kapasitasMaksimal){
        this.nomorResi = nomorResi;
        this.namaPemilik = namaPemilik;
        this.kapasitasMaksimal = kapasitasMaksimal;
        this.beratMuatanSaatIni = 0;
    }

    public String getNomorResi(){
        return nomorResi;
    }
    public String getNamaPemilik(){
        return namaPemilik;
    }
    public double getKapasitasMaksimal(){
        return kapasitasMaksimal;
    }
    public double getBeratMuatanSaatIni(){
        return beratMuatanSaatIni;
    }

    public void tambahMuatan(double berat){
        if (beratMuatanSaatIni + berat <= kapasitasMaksimal){
            beratMuatanSaatIni += berat;
        } else {
            System.out.println("Maaf, berat muatan melebihi kapasitas maksimal kontainer.");
        }
    }

    // Aturan keamanan: sekali bongkar muatan maksimal hanya 50% dari muatan saat ini
    public void turunkanMuatan(double berat){
        double batasMaksimal = beratMuatanSaatIni * 0.5;
        if (berat > batasMaksimal){
            System.out.println("Sorry, for safety reasons, a single cargo unloading operation cannot exceed 50% of the current load!");
        } else if (berat <= beratMuatanSaatIni){
            beratMuatanSaatIni -= berat;
        } else {
            System.out.println("Maaf, berat yang diturunkan melebihi muatan saat ini.");
        }
    }
}
