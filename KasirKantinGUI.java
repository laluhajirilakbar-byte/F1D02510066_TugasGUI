import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class KasirKantinGUI extends JFrame implements ActionListener {
    
    JTextField txtNama;
    JPasswordField txtPin;
    JRadioButton rbMakanSini, rbBungkus;
    ButtonGroup grupTipe;
    JComboBox<String> cbMenu;
    JSpinner spnJumlah;
    JCheckBox chkEsTeh, chkKerupuk, chkTelur;
    JSlider sldPedas;
    JTextArea txtCatatan, txtStruk;
    JButton btnPesan, btnReset, btnKeluar, btnHapus;
    JMenuItem menuReset, menuKeluar, menuTentang;
    DefaultTableModel modelTabel;
    JTable tabelPesanan;
    JLabel lblTotalOmzet;

    Color warnaBg = new Color(240, 246, 252);         
    Color warnaHeader = new Color(30, 81, 123);       
    Color warnaTeks = new Color(33, 47, 61);          
    Color warnaHijau = new Color(39, 174, 96);        
    Color warnaOranye = new Color(243, 156, 18);      
    Color warnaMerah = new Color(231, 76, 60);        
    Color warnaStruk = new Color(255, 253, 231);     
    public KasirKantinGUI() {

        setTitle("Tugas GUI Java - Kasir Kantin Kampus");
        setSize(790, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);
        getContentPane().setBackground(warnaBg);

        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(Color.WHITE);

        JMenu menuFile = new JMenu("File");
        menuReset = new JMenuItem("Reset Form");
        menuKeluar = new JMenuItem("Keluar");
        menuFile.add(menuReset);
        menuFile.add(menuKeluar);

        JMenu menuInfo = new JMenu("Info");
        menuTentang = new JMenuItem("Tentang Program");
        menuInfo.add(menuTentang);

        menuBar.add(menuFile);
        menuBar.add(menuInfo);
        setJMenuBar(menuBar);

        JPanel panelHeader = new JPanel();
        panelHeader.setBackground(warnaHeader);
        panelHeader.setBounds(0, 0, 790, 50);
        panelHeader.setLayout(new BorderLayout());
        add(panelHeader);

        JLabel lblJudul = new JLabel("KASIR KANTIN KAMPUS SEDERHANA", JLabel.CENTER);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 18));
        lblJudul.setForeground(Color.WHITE);
        panelHeader.add(lblJudul, BorderLayout.CENTER);

        JLabel lblNama = new JLabel("Nama Pembeli:");
        lblNama.setForeground(warnaTeks);
        lblNama.setBounds(20, 68, 115, 25);
        add(lblNama);

        txtNama = new JTextField();
        txtNama.setBounds(140, 68, 220, 25);
        add(txtNama);

        JLabel lblPin = new JLabel("PIN Kasir:");
        lblPin.setForeground(warnaTeks);
        lblPin.setBounds(20, 103, 115, 25);
        add(lblPin);

        txtPin = new JPasswordField();
        txtPin.setBounds(140, 103, 220, 25);
        add(txtPin);

        JLabel lblTipe = new JLabel("Tipe Pesanan:");
        lblTipe.setForeground(warnaTeks);
        lblTipe.setBounds(20, 138, 115, 25);
        add(lblTipe);

        rbMakanSini = new JRadioButton("Makan Sini", true);
        rbMakanSini.setBackground(warnaBg);
        rbMakanSini.setForeground(warnaTeks);
        rbMakanSini.setBounds(140, 138, 110, 25);

        rbBungkus = new JRadioButton("Bungkus");
        rbBungkus.setBackground(warnaBg);
        rbBungkus.setForeground(warnaTeks);
        rbBungkus.setBounds(255, 138, 105, 25);

        grupTipe = new ButtonGroup();
        grupTipe.add(rbMakanSini);
        grupTipe.add(rbBungkus);
        add(rbMakanSini);
        add(rbBungkus);

        JLabel lblMenu = new JLabel("Pilih Menu:");
        lblMenu.setForeground(warnaTeks);
        lblMenu.setBounds(20, 173, 115, 25);
        add(lblMenu);

        String[] daftarMenu = {
            "Nasi Goreng - Rp 15000",
            "Mie Ayam - Rp 12000",
            "Ayam Geprek - Rp 16000",
            "Bakso - Rp 13000"
        };
        cbMenu = new JComboBox<>(daftarMenu);
        cbMenu.setBackground(Color.WHITE);
        cbMenu.setBounds(140, 173, 220, 25);
        add(cbMenu);

        JLabel lblJumlah = new JLabel("Jumlah Porsi:");
        lblJumlah.setForeground(warnaTeks);
        lblJumlah.setBounds(20, 208, 115, 25);
        add(lblJumlah);

        spnJumlah = new JSpinner(new SpinnerNumberModel(1, 1, 20, 1));
        spnJumlah.setBounds(140, 208, 80, 25);
        add(spnJumlah);

        JLabel lblTambahan = new JLabel("Tambahan:");
        lblTambahan.setForeground(warnaTeks);
        lblTambahan.setBounds(20, 243, 115, 25);
        add(lblTambahan);

        chkEsTeh = new JCheckBox("Es Teh (4rb)");
        chkEsTeh.setBackground(warnaBg);
        chkEsTeh.setForeground(warnaTeks);
        chkEsTeh.setBounds(140, 243, 115, 25);

        chkKerupuk = new JCheckBox("Kerupuk (2rb)");
        chkKerupuk.setBackground(warnaBg);
        chkKerupuk.setForeground(warnaTeks);
        chkKerupuk.setBounds(255, 243, 120, 25);

        chkTelur = new JCheckBox("Telur Dadar (5rb)");
        chkTelur.setBackground(warnaBg);
        chkTelur.setForeground(warnaTeks);
        chkTelur.setBounds(140, 273, 150, 25);

        add(chkEsTeh);
        add(chkKerupuk);
        add(chkTelur);

        JLabel lblPedas = new JLabel("Level Pedas:");
        lblPedas.setForeground(warnaTeks);
        lblPedas.setBounds(20, 308, 115, 25);
        add(lblPedas);

        sldPedas = new JSlider(0, 5, 1);
        sldPedas.setBackground(warnaBg);
        sldPedas.setForeground(warnaTeks);
        sldPedas.setMajorTickSpacing(1);
        sldPedas.setPaintTicks(true);
        sldPedas.setPaintLabels(true);
        sldPedas.setBounds(140, 308, 220, 45);
        add(sldPedas);

        JLabel lblCatatan = new JLabel("Catatan:");
        lblCatatan.setForeground(warnaTeks);
        lblCatatan.setBounds(20, 363, 115, 25);
        add(lblCatatan);

        txtCatatan = new JTextArea();
        txtCatatan.setLineWrap(true);
        JScrollPane scrollCatatan = new JScrollPane(txtCatatan);
        scrollCatatan.setBounds(140, 363, 220, 60);
        add(scrollCatatan);

        btnPesan = new JButton("Pesan");
        btnPesan.setBackground(warnaHijau);
        btnPesan.setForeground(Color.WHITE);
        btnPesan.setFont(new Font("Arial", Font.BOLD, 12));
        btnPesan.setFocusPainted(false);
        btnPesan.setBounds(20, 442, 105, 34);
        add(btnPesan);

        btnReset = new JButton("Reset");
        btnReset.setBackground(warnaOranye);
        btnReset.setForeground(Color.WHITE);
        btnReset.setFont(new Font("Arial", Font.BOLD, 12));
        btnReset.setFocusPainted(false);
        btnReset.setBounds(135, 442, 105, 34);
        add(btnReset);

        btnKeluar = new JButton("Keluar");
        btnKeluar.setBackground(warnaMerah);
        btnKeluar.setForeground(Color.WHITE);
        btnKeluar.setFont(new Font("Arial", Font.BOLD, 12));
        btnKeluar.setFocusPainted(false);
        btnKeluar.setBounds(250, 442, 110, 34);
        add(btnKeluar);

        // Area Struk Pesanan (JTextArea)
        JLabel lblStruk = new JLabel("Struk Pesanan Terakhir:");
        lblStruk.setFont(new Font("Arial", Font.BOLD, 12));
        lblStruk.setForeground(warnaHeader);
        lblStruk.setBounds(395, 68, 200, 20);
        add(lblStruk);

        txtStruk = new JTextArea();
        txtStruk.setEditable(false);
        txtStruk.setBackground(warnaStruk);
        txtStruk.setForeground(warnaTeks);
        txtStruk.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollStruk = new JScrollPane(txtStruk);
        scrollStruk.setBorder(BorderFactory.createLineBorder(warnaHeader, 1));
        scrollStruk.setBounds(395, 93, 360, 148);
        add(scrollStruk);

        // Tabel Riwayat Pesanan (JTable)
        JLabel lblRiwayat = new JLabel("Riwayat Pesanan:");
        lblRiwayat.setFont(new Font("Arial", Font.BOLD, 12));
        lblRiwayat.setForeground(warnaHeader);
        lblRiwayat.setBounds(395, 252, 200, 20);
        add(lblRiwayat);

        String[] kolom = {"Pembeli", "Menu", "Qty", "Tipe", "Total (Rp)"};
        modelTabel = new DefaultTableModel(kolom, 0);
        tabelPesanan = new JTable(modelTabel);
        tabelPesanan.setBackground(Color.WHITE);
        tabelPesanan.setSelectionBackground(new Color(174, 214, 241));
        tabelPesanan.getTableHeader().setBackground(warnaHeader);
        tabelPesanan.getTableHeader().setForeground(Color.WHITE);
        tabelPesanan.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        JScrollPane scrollTabel = new JScrollPane(tabelPesanan);
        scrollTabel.setBorder(BorderFactory.createLineBorder(warnaHeader, 1));
        scrollTabel.setBounds(395, 277, 360, 146);
        add(scrollTabel);

        btnHapus = new JButton("Hapus Baris Terpilih");
        btnHapus.setBackground(warnaMerah);
        btnHapus.setForeground(Color.WHITE);
        btnHapus.setFont(new Font("Arial", Font.BOLD, 12));
        btnHapus.setFocusPainted(false);
        btnHapus.setBounds(395, 442, 165, 34);
        add(btnHapus);

        lblTotalOmzet = new JLabel("Total Omzet: Rp 0");
        lblTotalOmzet.setFont(new Font("Arial", Font.BOLD, 13));
        lblTotalOmzet.setForeground(new Color(25, 111, 61));
        lblTotalOmzet.setBounds(575, 446, 185, 25);
        add(lblTotalOmzet);
    }

    void tampilkan() {
        btnPesan.addActionListener(this);
        btnReset.addActionListener(this);
        btnKeluar.addActionListener(this);
        btnHapus.addActionListener(this);
        menuReset.addActionListener(this);
        menuKeluar.addActionListener(this);
        menuTentang.addActionListener(this);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnPesan) {
            prosesPesanan();
        } else if (e.getSource() == btnReset || e.getSource() == menuReset) {
            resetForm();
        } else if (e.getSource() == btnHapus) {
            hapusPesanan();
        } else if (e.getSource() == btnKeluar || e.getSource() == menuKeluar) {
            keluarAplikasi();
        } else if (e.getSource() == menuTentang) {
            JOptionPane.showMessageDialog(
                this,
                "Aplikasi Kasir Kantin Kampus v1.0 - Tugas Implementasi GUI Dasar Java Swing.",
                "Tentang Program",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    void prosesPesanan() {
        String nama = txtNama.getText().trim();
        String pin = new String(txtPin.getPassword()).trim();

        if (nama.isEmpty() || pin.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama pembeli dan PIN kasir harus diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String tipe = rbMakanSini.isSelected() ? "Makan Sini" : "Bungkus";

        int indeksMenu = cbMenu.getSelectedIndex();
        String namaMenu;
        int hargaMenu;

        switch (indeksMenu) {
            case 0:
                namaMenu = "Nasi Goreng";
                hargaMenu = 15000;
                break;
            case 1:
                namaMenu = "Mie Ayam";
                hargaMenu = 12000;
                break;
            case 2:
                namaMenu = "Ayam Geprek";
                hargaMenu = 16000;
                break;
            default:
                namaMenu = "Bakso";
                hargaMenu = 13000;
                break;
        }

        int jumlah = (int) spnJumlah.getValue();

        int hargaTambahan = 0;
        String tambahan = "";
        if (chkEsTeh.isSelected()) {
            hargaTambahan += 4000;
            tambahan += "Es Teh, ";
        }
        if (chkKerupuk.isSelected()) {
            hargaTambahan += 2000;
            tambahan += "Kerupuk, ";
        }
        if (chkTelur.isSelected()) {
            hargaTambahan += 5000;
            tambahan += "Telur Dadar, ";
        }
        if (tambahan.isEmpty()) {
            tambahan = "-";
        } else {
            tambahan = tambahan.substring(0, tambahan.length() - 2);
        }

        int levelPedas = sldPedas.getValue();
        String catatan = txtCatatan.getText().trim();
        if (catatan.isEmpty()) {
            catatan = "-";
        }

        int totalBayar = (hargaMenu * jumlah) + hargaTambahan;

        txtStruk.setText("");
        txtStruk.append("======= STRUK KANTIN KAMPUS =======\n");
        txtStruk.append("Pembeli   : " + nama + "\n");
        txtStruk.append("Tipe      : " + tipe + "\n");
        txtStruk.append("Menu      : " + namaMenu + " x " + jumlah + "\n");
        txtStruk.append("Tambahan  : " + tambahan + "\n");
        txtStruk.append("Pedas     : Level " + levelPedas + "\n");
        txtStruk.append("Catatan   : " + catatan + "\n");
        txtStruk.append("-----------------------------------\n");
        txtStruk.append("TOTAL     : Rp " + totalBayar + "\n");
        txtStruk.append("===================================");

        Object[] barisBaru = {nama, namaMenu, jumlah, tipe, totalBayar};
        modelTabel.addRow(barisBaru);
        hitungTotalOmzet();

        JOptionPane.showMessageDialog(this, "Pesanan berhasil diproses!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
    }

    void resetForm() {
        txtNama.setText("");
        txtPin.setText("");
        rbMakanSini.setSelected(true);
        cbMenu.setSelectedIndex(0);
        spnJumlah.setValue(1);
        chkEsTeh.setSelected(false);
        chkKerupuk.setSelected(false);
        chkTelur.setSelected(false);
        sldPedas.setValue(1);
        txtCatatan.setText("");
        txtNama.requestFocus();
    }

    void hapusPesanan() {
        int barisDipilih = tabelPesanan.getSelectedRow();
        if (barisDipilih == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris di tabel yang mau dihapus dulu!", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        modelTabel.removeRow(barisDipilih);
        hitungTotalOmzet();
    }

    void hitungTotalOmzet() {
        int totalOmzet = 0;
        for (int i = 0; i < modelTabel.getRowCount(); i++) {
            totalOmzet += (int) modelTabel.getValueAt(i, 4);
        }
        lblTotalOmzet.setText("Total Omzet: Rp " + totalOmzet);
    }

    void keluarAplikasi() {
        int jawab = JOptionPane.showConfirmDialog(this, "Yakin mau keluar dari aplikasi?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        KasirKantinGUI app = new KasirKantinGUI();
        app.tampilkan();
    }
}