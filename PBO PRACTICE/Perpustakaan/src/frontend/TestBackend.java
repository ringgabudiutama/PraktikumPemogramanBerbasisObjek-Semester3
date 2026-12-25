package frontend;

import backend.*;

public class TestBackend
{
    public static void main(String[] args)
    {
        // kategori
        Kategori kat1 = new Kategori("Novel", "Koleksi buku novel");
        Kategori kat2 = new Kategori("Referensi", "Buku referensi ilmiah");
        Kategori kat3 = new Kategori("Komik", "Komik anak-anak");

        kat1.save();  // insert
        kat2.save();
        kat3.save();

        kat2.setKeterangan("Koleksi buku referensi ilmiah");
        kat2.save();  // update

        kat3.delete();  // delete

        System.out.println("== Semua kategori ==");
        for (Kategori k : new Kategori().getAll())
        {
            System.out.println("Nama: " + k.getNama() + ", Ket: " + k.getKeterangan());
        }
        System.out.println("== Cari 'ilmiah' ==");
        for (Kategori k : new Kategori().search("ilmiah"))
        {
            System.out.println("Nama: " + k.getNama() + ", Ket: " + k.getKeterangan());
        }

        // anggota
        Anggota ang1 = new Anggota("Budi", "Malang", "08123456789");
        Anggota ang2 = new Anggota("Siti", "Surabaya", "08567891234");
        Anggota ang3 = new Anggota("Joko", "Kediri", "08111222333");

        ang1.save();
        ang2.save();
        ang3.save();

        ang2.setAlamat("Batu");
        ang2.save();

        ang3.delete();

        System.out.println("== Semua anggota ==");
        for (Anggota a : new Anggota().getAll())
        {
            System.out.println("Nama: " + a.getNama() + ", Alamat: " + a.getAlamat() + ", Telp: " + a.getTelepon());
        }
        System.out.println("== Cari 'batu' ==");
        for (Anggota a : new Anggota().search("batu"))
        {
            System.out.println("Nama: " + a.getNama() + ", Alamat: " + a.getAlamat());
        }

        // buku
        Kategori novel = new Kategori().getById(kat1.getIdkategori());
        Kategori referensi = new Kategori().getById(kat2.getIdkategori());

        Buku buku1 = new Buku(novel, "Timun Mas", "Elex Media", "Bang Supit");
        Buku buku2 = new Buku(referensi, "Metode Linier", "Springer", "Alex Baldwin");
        Buku buku3 = new Buku(novel, "Bintang Terang", "Erlangga", "Mat Sewoot");

        buku1.save();
        buku2.save();
        buku3.save();

        buku2.setJudul("Aljabar Linier");
        buku2.save();

        buku3.delete();

        System.out.println("== Semua buku ==");
        for (Buku b : new Buku().getAll())
        {
            System.out.println("Kategori: " + b.getKategori().getNama() + ", Judul: " + b.getJudul());
        }
        System.out.println("== Cari 'timun' ==");
        for (Buku b : new Buku().search("timun"))
        {
            System.out.println("Kategori: " + b.getKategori().getNama() + ", Judul: " + b.getJudul());
        }

        // peminjaman
        Peminjaman p1 = new Peminjaman(ang1, buku1, "2026-12-01", "");   // belum kembali
        p1.save();
        p1.setTanggalKembali("2026-12-05");                                // kembali
        p1.save();

        System.out.println("== Semua peminjaman ==");
        for (Peminjaman p : new Peminjaman().getAll())
        {
            System.out.println("Anggota: " + p.getAnggota().getNama()
                    + ", Buku: " + p.getBuku().getJudul()
                    + ", Pinjam: " + p.getTanggalPinjam()
                    + ", Kembali: " + p.getTanggalKembali());
        }
    }
}
