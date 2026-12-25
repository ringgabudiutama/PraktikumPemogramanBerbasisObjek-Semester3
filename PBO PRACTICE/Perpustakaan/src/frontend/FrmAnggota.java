package frontend;

import backend.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmAnggota extends JFrame
{
    public FrmAnggota()
    {
        initComponents();
        Tema.terapkan(this, "Data Anggota");   // pasang tema
        kosongkanForm();
        tampilkanData();
    }

    public void kosongkanForm()
    {
        txtIdAnggota.setText("0");
        txtNama.setText("");
        txtAlamat.setText("");
        txtTelepon.setText("");
    }

    // isi tabel dari list
    private void isiTabel(ArrayList<Anggota> list)
    {
        String[] kolom = {"ID", "Nama", "Alamat", "Telepon"};
        Object rowData[] = new Object[4];

        tblAnggota.setModel(new DefaultTableModel(new Object[][] {}, kolom));

        for (Anggota ang : list)
        {
            rowData[0] = ang.getIdanggota();
            rowData[1] = ang.getNama();
            rowData[2] = ang.getAlamat();
            rowData[3] = ang.getTelepon();
            ((DefaultTableModel) tblAnggota.getModel()).addRow(rowData);
        }
    }

    public void tampilkanData()
    {
        isiTabel(new Anggota().getAll());
    }

    public void cari(String keyword)
    {
        isiTabel(new Anggota().search(keyword));
    }

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt)
    {
        Anggota ang = new Anggota();
        ang.setIdanggota(Integer.parseInt(txtIdAnggota.getText()));
        ang.setNama(txtNama.getText());
        ang.setAlamat(txtAlamat.getText());
        ang.setTelepon(txtTelepon.getText());
        ang.save();
        txtIdAnggota.setText(Integer.toString(ang.getIdanggota()));
        tampilkanData();
    }

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt)
    {
        DefaultTableModel model = (DefaultTableModel) tblAnggota.getModel();
        int row = tblAnggota.getSelectedRow();
        if (row < 0)
        {
            JOptionPane.showMessageDialog(this, "Pilih data di tabel dulu!");
            return;
        }

        Anggota ang = new Anggota().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));
        // tanya dulu sebelum hapus
        int jawab = JOptionPane.showConfirmDialog(this, "Yakin hapus data ini?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION)
        {
            ang.delete();
            kosongkanForm();
            tampilkanData();
        }
    }

    private void btnTambahBaruActionPerformed(java.awt.event.ActionEvent evt)
    {
        kosongkanForm();
    }

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt)
    {
        cari(txtCari.getText());
    }

    private void tblAnggotaMouseClicked(java.awt.event.MouseEvent evt)
    {
        DefaultTableModel model = (DefaultTableModel) tblAnggota.getModel();
        int row = tblAnggota.getSelectedRow();

        txtIdAnggota.setText(model.getValueAt(row, 0).toString());
        txtNama.setText(model.getValueAt(row, 1).toString());
        txtAlamat.setText(model.getValueAt(row, 2).toString());
        txtTelepon.setText(model.getValueAt(row, 3).toString());
    }

    // komponen form
    private JTextField txtIdAnggota, txtNama, txtAlamat, txtTelepon, txtCari;
    private JButton btnSimpan, btnHapus, btnTambahBaru, btnCari;
    private JTable tblAnggota;

    private void initComponents()
    {
        setTitle("Data Anggota");
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setLayout(null);

        add(lbl("IDAnggota", 20, 20));
        txtIdAnggota = new JTextField(); txtIdAnggota.setEnabled(false);
        txtIdAnggota.setBounds(130, 20, 80, 24); add(txtIdAnggota);
        add(lbl("Nama", 20, 55));
        txtNama = new JTextField(); txtNama.setBounds(130, 55, 300, 24); add(txtNama);
        add(lbl("Alamat", 20, 90));
        txtAlamat = new JTextField(); txtAlamat.setBounds(130, 90, 300, 24); add(txtAlamat);
        add(lbl("Telepon", 20, 125));
        txtTelepon = new JTextField(); txtTelepon.setBounds(130, 125, 200, 24); add(txtTelepon);

        btnSimpan = new JButton("Simpan"); btnSimpan.setBounds(20, 165, 100, 26); add(btnSimpan);
        btnTambahBaru = new JButton("Tambah Baru"); btnTambahBaru.setBounds(20, 205, 120, 26); add(btnTambahBaru);
        btnHapus = new JButton("Hapus"); btnHapus.setBounds(150, 205, 90, 26); add(btnHapus);
        txtCari = new JTextField(); txtCari.setBounds(300, 205, 150, 26); add(txtCari);
        btnCari = new JButton("Cari"); btnCari.setBounds(460, 205, 80, 26); add(btnCari);

        tblAnggota = new JTable();
        JScrollPane sp = new JScrollPane(tblAnggota); sp.setBounds(20, 245, 520, 220); add(sp);

        btnSimpan.addActionListener(this::btnSimpanActionPerformed);
        btnHapus.addActionListener(this::btnHapusActionPerformed);
        btnTambahBaru.addActionListener(this::btnTambahBaruActionPerformed);
        btnCari.addActionListener(this::btnCariActionPerformed);
        tblAnggota.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) { tblAnggotaMouseClicked(evt); }
        });

        setSize(580, 525);
        setLocationRelativeTo(null);
    }

    private static JLabel lbl(String t, int x, int y)
    {
        JLabel l = new JLabel(t); l.setBounds(x, y, 110, 24); return l;
    }

    public static void main(String[] args)
    {
        java.awt.EventQueue.invokeLater(() -> new FrmAnggota().setVisible(true));
    }
}
