package frontend;

import backend.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmPeminjaman extends JFrame
{
    public FrmPeminjaman()
    {
        initComponents();
        Tema.terapkan(this, "Transaksi Peminjaman & Pengembalian");   // pasang tema
        kosongkanForm();
        tampilkanData();
    }

    public void kosongkanForm()
    {
        txtIdPeminjaman.setText("0");
        txtIdAnggota.setText("");
        txtIdBuku.setText("");
        lblNamaAnggota.setText("Nama Anggota");
        lblJudulBuku.setText("Judul Buku");
        txtTanggalPinjam.setText("");
        txtTanggalKembali.setText("");
    }

    public void tampilkanData()
    {
        String[] kolom = {"ID", "Anggota", "Buku", "Tgl Pinjam", "Tgl Kembali"};
        ArrayList<Peminjaman> list = new Peminjaman().getAll();
        Object rowData[] = new Object[5];

        tblPeminjaman.setModel(new DefaultTableModel(new Object[][] {}, kolom));

        for (Peminjaman p : list)
        {
            rowData[0] = p.getIdpeminjaman();
            rowData[1] = p.getAnggota().getIdanggota() + " - " + p.getAnggota().getNama();
            rowData[2] = p.getBuku().getIdbuku() + " - " + p.getBuku().getJudul();
            rowData[3] = p.getTanggalPinjam();
            rowData[4] = (p.getTanggalKembali() == null) ? "Belum kembali" : p.getTanggalKembali();
            ((DefaultTableModel) tblPeminjaman.getModel()).addRow(rowData);
        }
    }

    // cari nama anggota
    private void btnCariAnggotaActionPerformed(java.awt.event.ActionEvent evt)
    {
        try
        {
            Anggota ang = new Anggota().getById(Integer.parseInt(txtIdAnggota.getText().trim()));
            if (ang.getIdanggota() == 0)
            {
                lblNamaAnggota.setText("Anggota tidak ditemukan");
            }
            else
            {
                lblNamaAnggota.setText(ang.getNama());
            }
        }
        catch (NumberFormatException e)
        {
            lblNamaAnggota.setText("ID harus angka");
        }
    }

    // cari judul buku
    private void btnCariBukuActionPerformed(java.awt.event.ActionEvent evt)
    {
        try
        {
            Buku buku = new Buku().getById(Integer.parseInt(txtIdBuku.getText().trim()));
            if (buku.getIdbuku() == 0)
            {
                lblJudulBuku.setText("Buku tidak ditemukan");
            }
            else
            {
                lblJudulBuku.setText(buku.getJudul());
            }
        }
        catch (NumberFormatException e)
        {
            lblJudulBuku.setText("ID harus angka");
        }
    }

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt)
    {
        Anggota ang;
        Buku buku;
        try
        {
            ang = new Anggota().getById(Integer.parseInt(txtIdAnggota.getText().trim()));
            buku = new Buku().getById(Integer.parseInt(txtIdBuku.getText().trim()));
        }
        catch (NumberFormatException e)
        {
            JOptionPane.showMessageDialog(this, "ID Anggota dan ID Buku harus angka!");
            return;
        }

        if (ang.getIdanggota() == 0 || buku.getIdbuku() == 0)
        {
            JOptionPane.showMessageDialog(this, "ID Anggota / ID Buku tidak ditemukan!");
            return;
        }
        if (txtTanggalPinjam.getText().trim().isEmpty())
        {
            JOptionPane.showMessageDialog(this, "Tanggal pinjam wajib diisi (YYYY-MM-DD)!");
            return;
        }

        Peminjaman p = new Peminjaman();
        p.setIdpeminjaman(Integer.parseInt(txtIdPeminjaman.getText()));
        p.setAnggota(ang);
        p.setBuku(buku);
        p.setTanggalPinjam(txtTanggalPinjam.getText());
        p.setTanggalKembali(txtTanggalKembali.getText());   // kosong = belum kembali
        p.save();

        txtIdPeminjaman.setText(Integer.toString(p.getIdpeminjaman()));
        tampilkanData();
    }

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt)
    {
        DefaultTableModel model = (DefaultTableModel) tblPeminjaman.getModel();
        int row = tblPeminjaman.getSelectedRow();
        if (row < 0)
        {
            JOptionPane.showMessageDialog(this, "Pilih data di tabel dulu!");
            return;
        }

        Peminjaman p = new Peminjaman().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));
        // tanya dulu sebelum hapus
        int jawab = JOptionPane.showConfirmDialog(this, "Yakin hapus data ini?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION)
        {
            p.delete();
            kosongkanForm();
            tampilkanData();
        }
    }

    private void btnTambahBaruActionPerformed(java.awt.event.ActionEvent evt)
    {
        kosongkanForm();
    }

    // klik tabel -> data masuk ke form (buat pengembalian)
    private void tblPeminjamanMouseClicked(java.awt.event.MouseEvent evt)
    {
        DefaultTableModel model = (DefaultTableModel) tblPeminjaman.getModel();
        int row = tblPeminjaman.getSelectedRow();

        Peminjaman p = new Peminjaman().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));

        txtIdPeminjaman.setText(Integer.toString(p.getIdpeminjaman()));
        txtIdAnggota.setText(Integer.toString(p.getAnggota().getIdanggota()));
        lblNamaAnggota.setText(p.getAnggota().getNama());
        txtIdBuku.setText(Integer.toString(p.getBuku().getIdbuku()));
        lblJudulBuku.setText(p.getBuku().getJudul());
        txtTanggalPinjam.setText(p.getTanggalPinjam());
        txtTanggalKembali.setText(p.getTanggalKembali() == null ? "" : p.getTanggalKembali());
    }

    // komponen form
    private JTextField txtIdPeminjaman, txtIdAnggota, txtIdBuku, txtTanggalPinjam, txtTanggalKembali;
    private JLabel lblNamaAnggota, lblJudulBuku;
    private JButton btnCariAnggota, btnCariBuku, btnSimpan, btnTambahBaru, btnHapus;
    private JTable tblPeminjaman;

    private void initComponents()
    {
        setTitle("Transaksi Peminjaman");
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setLayout(null);

        add(lbl("ID", 20, 20));
        txtIdPeminjaman = new JTextField(); txtIdPeminjaman.setEnabled(false);
        txtIdPeminjaman.setBounds(130, 20, 80, 24); add(txtIdPeminjaman);

        add(lbl("ID Anggota", 20, 55));
        txtIdAnggota = new JTextField(); txtIdAnggota.setBounds(130, 55, 80, 24); add(txtIdAnggota);
        btnCariAnggota = new JButton("Cari"); btnCariAnggota.setBounds(220, 55, 70, 24); add(btnCariAnggota);
        lblNamaAnggota = new JLabel("Nama Anggota"); lblNamaAnggota.setBounds(300, 55, 250, 24); add(lblNamaAnggota);

        add(lbl("ID Buku", 20, 90));
        txtIdBuku = new JTextField(); txtIdBuku.setBounds(130, 90, 80, 24); add(txtIdBuku);
        btnCariBuku = new JButton("Cari"); btnCariBuku.setBounds(220, 90, 70, 24); add(btnCariBuku);
        lblJudulBuku = new JLabel("Judul Buku"); lblJudulBuku.setBounds(300, 90, 250, 24); add(lblJudulBuku);

        add(lbl("Tanggal Pinjam", 20, 125));
        txtTanggalPinjam = new JTextField(); txtTanggalPinjam.setBounds(130, 125, 160, 24); add(txtTanggalPinjam);
        JLabel f1 = new JLabel("Format: YYYY-MM-DD"); f1.setBounds(300, 125, 200, 24); add(f1);

        add(lbl("Tanggal Kembali", 20, 160));
        txtTanggalKembali = new JTextField(); txtTanggalKembali.setBounds(130, 160, 160, 24); add(txtTanggalKembali);
        JLabel f2 = new JLabel("Format: YYYY-MM-DD"); f2.setBounds(300, 160, 200, 24); add(f2);

        btnSimpan = new JButton("Simpan"); btnSimpan.setBounds(20, 200, 100, 26); add(btnSimpan);
        btnTambahBaru = new JButton("Tambah Baru"); btnTambahBaru.setBounds(20, 240, 120, 26); add(btnTambahBaru);
        btnHapus = new JButton("Hapus"); btnHapus.setBounds(150, 240, 90, 26); add(btnHapus);

        tblPeminjaman = new JTable();
        JScrollPane sp = new JScrollPane(tblPeminjaman); sp.setBounds(20, 280, 560, 220); add(sp);

        btnCariAnggota.addActionListener(this::btnCariAnggotaActionPerformed);
        btnCariBuku.addActionListener(this::btnCariBukuActionPerformed);
        btnSimpan.addActionListener(this::btnSimpanActionPerformed);
        btnHapus.addActionListener(this::btnHapusActionPerformed);
        btnTambahBaru.addActionListener(this::btnTambahBaruActionPerformed);
        tblPeminjaman.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) { tblPeminjamanMouseClicked(evt); }
        });

        setSize(620, 560);
        setLocationRelativeTo(null);
    }

    private static JLabel lbl(String t, int x, int y)
    {
        JLabel l = new JLabel(t); l.setBounds(x, y, 110, 24); return l;
    }

    public static void main(String[] args)
    {
        java.awt.EventQueue.invokeLater(() -> new FrmPeminjaman().setVisible(true));
    }
}
