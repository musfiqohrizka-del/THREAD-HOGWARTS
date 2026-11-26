import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.*;

public class Main extends JFrame implements Runnable {

    JButton btnTampilkan, btnTambah, btnUbah, btnHapus;
    JLabel lblStatus;
    DefaultTableModel model;
    JTable tabel;

    SiswaDAO dao = new SiswaDAO();

    String aksi;
    String nama;
    String asrama;
    int tahun;
    int id;

    public Main() {

        setTitle("Hogwarts Student Database");
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel header = new JPanel();
        header.setBackground(new Color(100, 35, 45));

        JLabel title = new JLabel("HOGWARTS STUDENT DATABASE");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);

        header.add(title);

        add(header, BorderLayout.NORTH);

        String[] kolom = {
            "ID", "Nama Siswa", "Asrama", "Tahun"
        };

        model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabel = new JTable(model);
        tabel.setRowHeight(28);

        JScrollPane scroll = new JScrollPane(tabel);

        JPanel buttonPanel = new JPanel();

        btnTampilkan = new JButton("Tampilkan");
        btnTambah = new JButton("Tambah");
        btnUbah = new JButton("Ubah");
        btnHapus = new JButton("Hapus");

        buttonPanel.add(btnTampilkan);
        buttonPanel.add(btnTambah);
        buttonPanel.add(btnUbah);
        buttonPanel.add(btnHapus);

        lblStatus = new JLabel("Status: Siap");

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(buttonPanel, BorderLayout.CENTER);
        bottomPanel.add(lblStatus, BorderLayout.SOUTH);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        mainPanel.add(scroll, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);

        btnTampilkan.addActionListener(e -> {
            mulaiProses("tampil");
        });

        btnTambah.addActionListener(e -> {

            nama = JOptionPane.showInputDialog(
                this, "Masukkan nama siswa:"
            );

            if (nama == null || nama.trim().isEmpty()) {
                return;
            }

            String[] pilihan = {
                "Gryffindor", "Slytherin",
                "Ravenclaw", "Hufflepuff"
            };

            asrama = (String) JOptionPane.showInputDialog(
                this,
                "Pilih asrama:",
                "Asrama",
                JOptionPane.QUESTION_MESSAGE,
                null,
                pilihan,
                pilihan[0]
            );

            if (asrama == null) {
                return;
            }

            String inputTahun = JOptionPane.showInputDialog(
                this, "Masukkan tahun:"
            );

            if (inputTahun == null) {
                return;
            }

            try {
                tahun = Integer.parseInt(inputTahun);
                mulaiProses("tambah");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    this, "Tahun harus berupa angka!"
                );
            }
        });

        btnUbah.addActionListener(e -> {

            int baris = tabel.getSelectedRow();

            if (baris == -1) {
                JOptionPane.showMessageDialog(
                    this, "Pilih data terlebih dahulu!"
                );
                return;
            }

            id = (int) model.getValueAt(baris, 0);

            nama = JOptionPane.showInputDialog(
                this, "Nama siswa:",
                model.getValueAt(baris, 1)
            );

            if (nama == null || nama.trim().isEmpty()) {
                return;
            }

            String[] pilihan = {
                "Gryffindor", "Slytherin",
                "Ravenclaw", "Hufflepuff"
            };

            asrama = (String) JOptionPane.showInputDialog(
                this,
                "Pilih asrama:",
                "Asrama",
                JOptionPane.QUESTION_MESSAGE,
                null,
                pilihan,
                model.getValueAt(baris, 2)
            );

            if (asrama == null) {
                return;
            }

            String inputTahun = JOptionPane.showInputDialog(
                this, "Tahun:",
                model.getValueAt(baris, 3)
            );

            if (inputTahun == null) {
                return;
            }

            try {
                tahun = Integer.parseInt(inputTahun);
                mulaiProses("ubah");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    this, "Tahun harus berupa angka!"
                );
            }
        });

        btnHapus.addActionListener(e -> {

            int baris = tabel.getSelectedRow();

            if (baris == -1) {
                JOptionPane.showMessageDialog(
                    this, "Pilih data terlebih dahulu!"
                );
                return;
            }

            id = (int) model.getValueAt(baris, 0);

            int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Hapus data siswa?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
            );

            if (konfirmasi == JOptionPane.YES_OPTION) {
                mulaiProses("hapus");
            }
        });
    }

    private void mulaiProses(String proses) {

        aksi = proses;

        btnTampilkan.setEnabled(false);
        btnTambah.setEnabled(false);
        btnUbah.setEnabled(false);
        btnHapus.setEnabled(false);

        lblStatus.setText("Sedang memproses data...");

        Thread thread = new Thread(this);
        thread.start();
    }

    @Override
    public void run() {

        String pesan = "";

        try {

            if (aksi.equals("tambah")) {
                dao.tambahData(nama, asrama, tahun);
                pesan = "Data berhasil ditambahkan!";

            } else if (aksi.equals("ubah")) {
                dao.ubahData(id, nama, asrama, tahun);
                pesan = "Data berhasil diubah!";

            } else if (aksi.equals("hapus")) {
                dao.hapusData(id);
                pesan = "Data berhasil dihapus!";

            } else if (aksi.equals("tampil")) {
                pesan = "Data berhasil ditampilkan!";
            }

            ArrayList<Object[]> daftarSiswa = dao.tampilkanData();

            String hasil = pesan;

            SwingUtilities.invokeLater(() -> {

                model.setRowCount(0);

                for (Object[] siswa : daftarSiswa) {
                    model.addRow(siswa);
                }

                lblStatus.setText("Status: " + hasil);

                btnTampilkan.setEnabled(true);
                btnTambah.setEnabled(true);
                btnUbah.setEnabled(true);
                btnHapus.setEnabled(true);
            });

        } catch (Exception e) {

            SwingUtilities.invokeLater(() -> {

                lblStatus.setText(
                    "Gagal: " + e.getMessage()
                );

                btnTampilkan.setEnabled(true);
                btnTambah.setEnabled(true);
                btnUbah.setEnabled(true);
                btnHapus.setEnabled(true);
            });
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Main().setVisible(true);
        });
    }
}
