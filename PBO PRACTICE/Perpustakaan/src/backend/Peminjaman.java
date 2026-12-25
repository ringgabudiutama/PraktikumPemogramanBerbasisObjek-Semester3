package backend;

import java.util.ArrayList;
import java.sql.*;

public class Peminjaman
{
    private int idpeminjaman;
    private Anggota anggota = new Anggota();
    private Buku buku = new Buku();
    private String tanggalPinjam;
    private String tanggalKembali;

    public int getIdpeminjaman() { return idpeminjaman; }
    public void setIdpeminjaman(int idpeminjaman) { this.idpeminjaman = idpeminjaman; }

    public Anggota getAnggota() { return anggota; }
    public void setAnggota(Anggota anggota) { this.anggota = anggota; }

    public Buku getBuku() { return buku; }
    public void setBuku(Buku buku) { this.buku = buku; }

    public String getTanggalPinjam() { return tanggalPinjam; }
    public void setTanggalPinjam(String tanggalPinjam) { this.tanggalPinjam = tanggalPinjam; }

    public String getTanggalKembali() { return tanggalKembali; }
    public void setTanggalKembali(String tanggalKembali) { this.tanggalKembali = tanggalKembali; }

    public Peminjaman()
    {
    }

    public Peminjaman(Anggota anggota, Buku buku, String tanggalPinjam, String tanggalKembali)
    {
        this.anggota = anggota;
        this.buku = buku;
        this.tanggalPinjam = tanggalPinjam;
        this.tanggalKembali = tanggalKembali;
    }

    private static final String SELECT_JOIN = "SELECT "
            + "     p.idpeminjaman, p.idanggota, p.idbuku, "
            + "     p.tanggalpinjam, p.tanggalkembali, "
            + "     a.nama AS namaanggota, "
            + "     b.judul AS judul "
            + "     FROM peminjaman p "
            + "     LEFT JOIN anggota a ON p.idanggota = a.idanggota "
            + "     LEFT JOIN buku b ON p.idbuku = b.idbuku ";

    private Peminjaman isiDariResultSet(ResultSet rs) throws SQLException
    {
        Peminjaman pinjam = new Peminjaman();
        pinjam.setIdpeminjaman(rs.getInt("idpeminjaman"));
        pinjam.getAnggota().setIdanggota(rs.getInt("idanggota"));
        pinjam.getAnggota().setNama(rs.getString("namaanggota"));
        pinjam.getBuku().setIdbuku(rs.getInt("idbuku"));
        pinjam.getBuku().setJudul(rs.getString("judul"));
        pinjam.setTanggalPinjam(rs.getString("tanggalpinjam"));
        pinjam.setTanggalKembali(rs.getString("tanggalkembali"));
        return pinjam;
    }

    public Peminjaman getById(int id)
    {
        Peminjaman pinjam = new Peminjaman();
        ResultSet rs = DBHelper.selectQuery(SELECT_JOIN
                + " WHERE p.idpeminjaman = '" + id + "'");
        try
        {
            while (rs.next())
            {
                pinjam = isiDariResultSet(rs);
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        return pinjam;
    }

    public ArrayList<Peminjaman> getAll()
    {
        return search("");
    }

    public ArrayList<Peminjaman> search(String keyword)
    {
        ArrayList<Peminjaman> ListPeminjaman = new ArrayList<>();
        ResultSet rs = DBHelper.selectQuery(SELECT_JOIN
                + " WHERE a.nama LIKE '%" + keyword + "%' "
                + " OR b.judul LIKE '%" + keyword + "%' "
                + " ORDER BY p.idpeminjaman");
        try
        {
            while (rs.next())
            {
                ListPeminjaman.add(isiDariResultSet(rs));
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        return ListPeminjaman;
    }

    // tanggal kosong -> NULL
    private String nilaiTanggal(String tgl)
    {
        if (tgl == null || tgl.trim().isEmpty())
        {
            return "NULL";
        }
        return "'" + tgl.trim() + "'";
    }

    public void save()
    {
        if (getById(idpeminjaman).getIdpeminjaman() == 0)
        {
            String SQL = "INSERT INTO peminjaman (idanggota, idbuku, tanggalpinjam, tanggalkembali) VALUES("
                    + "     '" + this.getAnggota().getIdanggota() + "', "
                    + "     '" + this.getBuku().getIdbuku() + "', "
                    + "     " + nilaiTanggal(this.tanggalPinjam) + ", "
                    + "     " + nilaiTanggal(this.tanggalKembali) + " "
                    + "     )";
            this.idpeminjaman = DBHelper.insertQueryGetId(SQL);
        }
        else
        {
            String SQL = "UPDATE peminjaman SET "
                    + "     idanggota = '" + this.getAnggota().getIdanggota() + "', "
                    + "     idbuku = '" + this.getBuku().getIdbuku() + "', "
                    + "     tanggalpinjam = " + nilaiTanggal(this.tanggalPinjam) + ", "
                    + "     tanggalkembali = " + nilaiTanggal(this.tanggalKembali) + " "
                    + "     WHERE idpeminjaman = '" + this.idpeminjaman + "'";
            DBHelper.executeQuery(SQL);
        }
    }

    public void delete()
    {
        String SQL = "DELETE FROM peminjaman WHERE idpeminjaman = '" + this.idpeminjaman + "'";
        DBHelper.executeQuery(SQL);
    }
}
