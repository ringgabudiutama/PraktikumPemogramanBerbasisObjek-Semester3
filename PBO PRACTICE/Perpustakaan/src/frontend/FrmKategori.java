package frontend;

import backend.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmKategori extends JFrame
{
    public FrmKategori()
    {
        initComponents();
        Tema.terapkan(this, "Data Kategori");   // pasang tema
        kosongkanForm();
        tampilkanData();
    }

    public void kosongkanForm()
    {
        txtIdKategori.setText("0");
        txtNama.setText("");
        txtKeterangan.setText("");
    }

    public void tampilkanData()
    {
        String[] kolom = {"ID", "Nama", "Keterangan"};
        ArrayList<Kategori> list = new Kategori().getAll();
        Object rowData[] = new Object[3];

        tblKategori.setModel(new DefaultTableModel(new Object[][] {}, kolom));

        for (Kategori kat : list)
        {
            rowData[0] = kat.getIdkategori();
            rowData[1] = kat.getNama();
            rowData[2] = kat.getKeterangan();
            ((DefaultTableModel) tblKategori.getModel()).addRow(rowData);
        }
    }

    public void cari(String keyword)
    {
        String[] kolom = {"ID", "Nama", "Keterangan"};
        ArrayList<Kategori> list = new Kategori().search(keyword);
        Object rowData[] = new Object[3];

        tblKategori.setModel(new DefaultTableModel(new Object[][] {}, kolom));

        for (Kategori kat : list)
        {
            rowData[0] = kat.getIdkategori();
            rowData[1] = kat.getNama();
            rowData[2] = kat.getKeterangan();
            ((DefaultTableModel) tblKategori.getModel()).addRow(rowData);
        }
    }

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt)
    {
        Kategori kat = new Kategori();
        kat.setIdkategori(Integer.parseInt(txtIdKategori.getText()));
        kat.setNama(txtNama.getText());
        kat.setKeterangan(txtKeterangan.getText());
        kat.save();
        txtIdKategori.setText(Integer.toString(kat.getIdkategori()));
        tampilkanData();
    }

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt)
    {
        DefaultTableModel model = (DefaultTableModel) tblKategori.getModel();
        int row = tblKategori.getSelectedRow();
        if (row < 0)
        {
            JOptionPane.showMessageDialog(this, "Pilih data di tabel dulu!");
            return;
        }

        Kategori kat = new Kategori().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));
        // tanya dulu sebelum hapus
        int jawab = JOptionPane.showConfirmDialog(this, "Yakihapus data ini?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION)
        {
            kat.delete();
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

    private void tblKategoriMouseClicked(java.awt.event.MouseEvent evt)
    {
        DefaultTableModel model = (DefaultTableModel) tblKategori.getModel();
        int row = tblKategori.getSelectedRow();

        txtIdKategori.setText(model.getValueAt(row, 0).toString());
        txtNama.setText(model.getValueAt(row, 1).toString());
        txtKeterangan.setText(model.getValueAt(row, 2).toString());
    }

    // komponen form
    private JTextField txtIdKategori, txtNama, txtKeterangan, txtCari;
    private JButton btnSimpan, btnHapus, btnTambahBaru, btnCari;
    private JTable tblKategori;

    private void initComponents()
    {
        setTitle("Data Kategori");
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setLayout(null);

        add(lbl("ID Kategori", 20, 20));
        txtIdKategori = new JTextField(); txtIdKategori.setEnabled(false);
        txtIdKategori.setBounds(130, 20, 80, 24); add(txtIdKategori);

        add(lbl("Nama", 20, 55));
        txtNama = new JTextField(); txtNama.setBounds(130, 55, 300, 24); add(txtNama);

        add(lbl("Keterangan", 20, 90));
        txtKeterangan = new JTextField(); txtKeterangan.setBounds(130, 90, 300, 24); add(txtKeterangan);

        btnSimpan = new JButton("Simpan"); btnSimpan.setBounds(20, 130, 100, 26); add(btnSimpan);
        btnTambahBaru = new JButton("Tambah Baru"); btnTambahBaru.setBounds(20, 170, 120, 26); add(btnTambahBaru);
        btnHapus = new JButton("Hapus"); btnHapus.setBounds(150, 170, 90, 26); add(btnHapus);
        txtCari = new JTextField(); txtCari.setBounds(300, 170, 150, 26); add(txtCari);
        btnCari = new JButton("Cari"); btnCari.setBounds(460, 170, 80, 26); add(btnCari);

        tblKategori = new JTable();
        JScrollPane sp = new JScrollPane(tblKategori); sp.setBounds(20, 210, 520, 220); add(sp);

        btnSimpan.addActionListener(this::btnSimpanActionPerformed);
        btnHapus.addActionListener(this::btnHapusActionPerformed);
        btnTambahBaru.addActionListener(this::btnTambahBaruActionPerformed);
        btnCari.addActionListener(this::btnCariActionPerformed);
        tblKategori.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) { tblKategoriMouseClicked(evt); }
        });

        setSize(580, 490);
        setLocationRelativeTo(null);
    }

    private static JLabel lbl(String t, int x, int y)
    {
        JLabel l = new JLabel(t); l.setBounds(x, y, 110, 24); return l;
    }

    public static void main(String[] args)
    {
        java.awt.EventQueue.invokeLater(() -> new FrmKategori().setVisible(true));
    }
}
