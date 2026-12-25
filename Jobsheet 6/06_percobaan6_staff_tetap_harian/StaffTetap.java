public class StaffTetap extends Staff {
    public String golongan;
    public int asuransi;

    public StaffTetap() {
    }

    public StaffTetap(String nama, String alamat, String jk, int umur,
                      int gaji, int lembur, int potongan, String golongan, int asuransi) {
        // CATATAN: sesuai kode jobsheet, urutan (potongan, lembur) ditukar terhadap
        // konstruktor Staff(..., lembur, potongan). Ini yang menghasilkan output
        // persis seperti contoh di jobsheet (Lembur=200000, Potongan=250000).
        super(nama, alamat, jk, umur, gaji, potongan, lembur);
        this.golongan = golongan;
        this.asuransi = asuransi;
    }

    public void tampilStaffTetap() {
        System.out.println("==============Data Staff Tetap===================");
        super.tampilDataStaff();
        System.out.println("Golongan        =" + golongan);
        System.out.println("Jumlah Asuransi =" + asuransi);
        System.out.println("Gaji Bersih     =" + (gaji + lembur - potongan - asuransi));
    }
}
