package frontend;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.JTableHeader;

// warna & font untuk semua form
public class Tema
{
    // warna
    public static final Color WARNA_UTAMA       = Color.decode("#8b1010");  // header
    public static final Color WARNA_LATAR       = Color.decode("#faf4f4");  // latar
    public static final Color WARNA_SIMPAN      = Color.decode("#28A745");  // simpan
    public static final Color WARNA_HAPUS       = Color.decode("#DC3545");  // hapus
    public static final Color WARNA_CARI        = Color.decode("#007BFF");  // cari
    public static final Color WARNA_TEKS_TOMBOL = Color.decode("#ffffff");  // teks tombol
    public static final Color WARNA_PILIH       = Color.decode("#FFD54F");  // baris dipilih

    public static final String NAMA_FONT = "Segoe UI";
    public static final Font FONT_JUDUL  = new Font(NAMA_FONT, Font.BOLD, 20);
    public static final Font FONT_BIASA  = new Font(NAMA_FONT, Font.PLAIN, 13);
    public static final Font FONT_TOMBOL = new Font(NAMA_FONT, Font.BOLD, 13);

    private static final int TINGGI_HEADER = 60;

    public static void terapkan(JFrame form, String judul)
    {
        Container isi = form.getContentPane();
        isi.setBackground(WARNA_LATAR);

        // geser komponen ke bawah buat header
        for (Component c : isi.getComponents())
        {
            c.setLocation(c.getX(), c.getY() + TINGGI_HEADER);
        }
        form.setSize(form.getWidth(), form.getHeight() + TINGGI_HEADER);

        // header judul
        JLabel header = new JLabel(judul);
        header.setOpaque(true);
        header.setBackground(WARNA_UTAMA);
        header.setForeground(Color.WHITE);
        header.setFont(FONT_JUDUL);
        header.setBorder(new EmptyBorder(0, 20, 0, 0));
        header.setBounds(0, 0, 2000, TINGGI_HEADER);
        isi.add(header);

        // warnai komponen
        for (Component c : isi.getComponents())
        {
            if (c == header) continue;
            warnai(c);
        }
        form.setLocationRelativeTo(null);
    }

    private static void warnai(Component c)
    {
        if (c instanceof JButton)
        {
            JButton b = (JButton) c;
            String teks = b.getText();
            if (teks.equals("Simpan"))      tombol(b, WARNA_SIMPAN);
            else if (teks.equals("Hapus"))  tombol(b, WARNA_HAPUS);
            else if (teks.equals("Cari"))   tombol(b, WARNA_CARI);
            else                            tombol(b, WARNA_UTAMA);
        }
        else if (c instanceof JScrollPane)
        {
            JScrollPane sp = (JScrollPane) c;
            sp.getViewport().setBackground(Color.WHITE);
            sp.setBorder(new LineBorder(WARNA_UTAMA, 1));
            if (sp.getViewport().getView() instanceof JTable)
            {
                tabel((JTable) sp.getViewport().getView());
            }
        }
        else if (c instanceof JTextField)
        {
            JTextField t = (JTextField) c;
            t.setFont(FONT_BIASA);
            t.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(new Color(180, 190, 205), 1),
                    new EmptyBorder(2, 6, 2, 6)));
        }
        else if (c instanceof JLabel || c instanceof JComboBox)
        {
            c.setFont(FONT_BIASA);
        }
    }

    public static void tombol(JButton b, Color warna)
    {
        b.setBackground(warna);
        b.setForeground(WARNA_TEKS_TOMBOL);
        b.setFont(FONT_TOMBOL);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void tabel(JTable t)
    {
        t.setFont(FONT_BIASA);
        t.setRowHeight(26);
        t.setSelectionBackground(WARNA_PILIH);
        t.setSelectionForeground(Color.BLACK);
        t.setGridColor(new Color(220, 225, 232));

        JTableHeader h = t.getTableHeader();
        h.setBackground(WARNA_UTAMA);
        h.setForeground(Color.WHITE);
        h.setFont(FONT_TOMBOL);
        h.setOpaque(true);
    }
}
