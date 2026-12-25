public class Main {
    public static void main(String[] args) {
        // Dynamic method dispatch: referensi bertipe Manusia,
        // objek bertipe Dosen / Mahasiswa
        Manusia m;

        m = new Manusia();
        m.bernafas();
        m.makan();

        System.out.println("---");
        m = new Dosen();
        m.bernafas();
        m.makan();          // memanggil Dosen.makan()
        ((Dosen) m).lembur();

        System.out.println("---");
        m = new Mahasiswa();
        m.bernafas();
        m.makan();          // memanggil Mahasiswa.makan()
        ((Mahasiswa) m).tidur();
    }
}
