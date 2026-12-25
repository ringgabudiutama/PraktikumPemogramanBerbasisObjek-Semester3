public class Manajer extends Pegawai {
    public String departemen;

    public void IsiData(String n, String d) {
        nama = n;
        departemen = d;
    }

    public void tampil() {
        System.out.println("Nama: " + nama);
        System.out.println("Departemen: " + departemen);
    }
}
