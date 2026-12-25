package frontend;

import backend.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.DefaultComboBoxModel;

public class FrmBuku extends JFrame
{
    public FrmBuku()
    {
        initComponents();
        Tema.terapkan(this, "Data Buku");   // pasang tema
        kosongkanForm();
        tampilkanCmbKategori();
        tampilkanData();
    }

    public void kosongkanForm()
    {
        txtIdBuku.setText("0");
        cmbKategori.setSelectedIndex(-1);
        txtJudul.setText("");
        txtPenerbit.setText("");
        txtPenulis.setText("");
    }

    private void isiTabel(ArrayList<Buku> list)
    {
        String[] kolom = {"ID", "Kategori", "Judul", "Penerbit", "Penulis"};
        Object rowData[] = new Object[5];

        tblBuku.setModel(new DefaultTableModel(new Object[][] {}, kolom));

        for (Buku buku : list)
        {
            rowData[0] = buku.getIdbuku();
            rowData[1] = buku.getKategori().getNama();
            rowData[2] = buku.getJudul();
            rowData[3] = buku.getPenerbit();
            rowData[4] = buku.getPenulis();
            ((DefaultTableModel) tblBuku.getModel()).addRow(rowData);
        }
    }

    public void tampilkanData()
    {
        isiTabel(new Buku().getAll());
    }

    public void cari(String keyword)
    {
        isiTabel(new Buku().search(keyword));
    }

    public void tampilkanCmbKategori()
    {
        cmbKategori.setModel(new DefaultComboBoxModel(new Kategori().getAll().toArray()));
    }

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt)
    {
        if (cmbKategori.getSelectedItem() == null)
        {
            JOptionPane.showMessageDialog(this, "Pilih kategori dulu!");
            return;
        }

        Buku buku = new Buku();
        buku.setIdbuku(Integer.parseInt(txtIdBuku.getText()));
        buku.setKategori((Kategori) cmbKategori.getSelectedItem());
        buku.setJudul(txtJudul.getText());
        buku.setPenerbit(txtPenerbit.getText());
        buku.setPenulis(txtPenulis.getText());
        buku.save();
        txtIdBuku.setText(Integer.toString(buku.getIdbuku()));
        tampilkanData();
    }

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt)
    {
        DefaultTableModel model = (DefaultTableModel) tblBuku.getModel();
        int row = tblBuku.getSelectedRow();
        if (row < 0)
        {
            JOptionPane.showMessageDialog(this, "Pilih data di tabel dulu!");
            return;
        }

        Buku buku = new Buku().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));
        // tanya dulu sebelum hapus
        int jawab = JOptionPane.showConfirmDialog(this, "Yakin hapus data ini?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION)
        {
            buku.delete();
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

    private void tblBukuMouseClicked(java.awt.event.MouseEvent evt)
    {
        DefaultTableModel model = (DefaultTableModel) tblBuku.getModel();
        int row = tblBuku.getSelectedRow();

        txtIdBuku.setText(model.getValueAt(row, 0).toString());
        // set combo sesuai kategori di tabel
        for (int i = 0; i < cmbKategori.getItemCount(); i++)
        {
            Kategori k = (Kategori) cmbKategori.getItemAt(i);
            if (k.getNama().equals(model.getValueAt(row, 1)))
            {
                cmbKategori.setSelectedIndex(i);
                break;
            }
        }
        txtJudul.setText(model.getValueAt(row, 2).toString());
        txtPenerbit.setText(model.getValueAt(row, 3).toString());
        txtPenulis.setText(model.getValueAt(row, 4).toString());
    }

    // komponen form
    private JTextField txtIdBuku, txtJudul, txtPenerbit, txtPenulis, txtCari;
    private JComboBox cmbKategori;
    private JButton btnSimpan, btnHapus, btnTambahBaru, btnCari;
    private JTable tblBuku;

    private void initComponents()
    {
        setTitle("Data Buku");
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setLayout(null);

        add(lbl("ID Buku", 20, 20));
        txtIdBuku = new JTextField(); txtIdBuku.setEnabled(false);
        txtIdBuku.setBounds(130, 20, 80, 24); add(txtIdBuku);
        add(lbl("Kategori", 20, 55));
        cmbKategori = new JComboBox(); cmbKategori.setBounds(130, 55, 200, 24); add(cmbKategori);
        add(lbl("Judul", 20, 90));
        txtJudul = new JTextField(); txtJudul.setBounds(130, 90, 300, 24); add(txtJudul);
        add(lbl("Penerbit", 20, 125));
        txtPenerbit = new JTextField(); txtPenerbit.setBounds(130, 125, 300, 24); add(txtPenerbit);
        add(lbl("Penulis", 20, 160));
        txtPenulis = new JTextField(); txtPenulis.setBounds(130, 160, 300, 24); add(txtPenulis);

        btnSimpan = new JButton("Simpan"); btnSimpan.setBounds(20, 200, 100, 26); add(btnSimpan);
        btnTambahBaru = new JButton("Tambah Baru"); btnTambahBaru.setBounds(20, 240, 120, 26); add(btnTambahBaru);
        btnHapus = new JButton("Hapus"); btnHapus.setBounds(150, 240, 90, 26); add(btnHapus);
        txtCari = new JTextField(); txtCari.setBounds(300, 240, 150, 26); add(txtCari);
        btnCari = new JButton("Cari"); btnCari.setBounds(460, 240, 80, 26); add(btnCari);

        tblBuku = new JTable();
        JScrollPane sp = new JScrollPane(tblBuku); sp.setBounds(20, 280, 520, 220); add(sp);

        btnSimpan.addActionListener(this::btnSimpanActionPerformed);
        btnHapus.addActionListener(this::btnHapusActionPerformed);
        btnTambahBaru.addActionListener(this::btnTambahBaruActionPerformed);
        btnCari.addActionListener(this::btnCariActionPerformed);
        tblBuku.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) { tblBukuMouseClicked(evt); }
        });

        setSize(580, 560);
        setLocationRelativeTo(null);
    }

    private static JLabel lbl(String t, int x, int y)
    {
        JLabel l = new JLabel(t); l.setBounds(x, y, 110, 24); return l;
    }

    public static void main(String[] args)
    {
        java.awt.EventQueue.invokeLater(() -> new FrmBuku().setVisible(true));
    }
}
