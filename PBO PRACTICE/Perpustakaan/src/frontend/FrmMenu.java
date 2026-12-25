package frontend;

import java.awt.*;
import javax.swing.*;

public class FrmMenu extends JFrame
{
    public FrmMenu()
    {
        setTitle("Sistem Informasi Perpustakaan By Ringga ");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel sub = new JLabel("Pilih menu di bawah ini:");
        sub.setBounds(30, 20, 300, 24);
        add(sub);

        JButton btnKategori   = new JButton("Data Kategori");
        JButton btnAnggota    = new JButton("Data Anggota");
        JButton btnBuku       = new JButton("Data Buku");
        JButton btnPeminjaman = new JButton("Peminjaman");

        btnKategori.setBounds(30, 60, 200, 60);
        btnAnggota.setBounds(250, 60, 200, 60);
        btnBuku.setBounds(30, 140, 200, 60);
        btnPeminjaman.setBounds(250, 140, 200, 60);

        add(btnKategori);
        add(btnAnggota);
        add(btnBuku);
        add(btnPeminjaman);

        // buka form
        btnKategori.addActionListener(e -> new FrmKategori().setVisible(true));
        btnAnggota.addActionListener(e -> new FrmAnggota().setVisible(true));
        btnBuku.addActionListener(e -> new FrmBuku().setVisible(true));
        btnPeminjaman.addActionListener(e -> new FrmPeminjaman().setVisible(true));

        setSize(495, 260);
        Tema.terapkan(this, "Sistem Informasi Perpustakaan By Ringga");

        Font besar = new Font(Tema.NAMA_FONT, Font.BOLD, 15);
        btnKategori.setFont(besar);
        btnAnggota.setFont(besar);
        btnBuku.setFont(besar);
        btnPeminjaman.setFont(besar);
    }

    public static void main(String[] args)
    {
        java.awt.EventQueue.invokeLater(() -> new FrmMenu().setVisible(true));
    }
}
