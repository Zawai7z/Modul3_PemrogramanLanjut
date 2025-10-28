import javax.swing.*;
import java.awt.*;
import java.util.Queue;

public class AntrianGUI extends JFrame {
    private JTextField namaField;
    private JComboBox<String> poliBox;
    private JTextArea outputArea;
    private Antrian antrian = new Antrian();

    public AntrianGUI() {
        setTitle("Sistem Antrian Rumah Sakit");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Input Pasien"));

        namaField = new JTextField();
        poliBox = new JComboBox<>(new String[] { "Umum", "Gigi", "Anak", "Penyakit Dalam" });

        inputPanel.add(new JLabel("Nama Pasien:"));
        inputPanel.add(namaField);
        inputPanel.add(new JLabel("Poli Tujuan:"));
        inputPanel.add(poliBox);

        JButton tambahButton = new JButton("Tambah Pasien");
        JButton panggilButton = new JButton("Panggil Pasien");
        inputPanel.add(tambahButton);
        inputPanel.add(panggilButton);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(outputArea);

        JButton lihatButton = new JButton("Lihat Semua Antrian");

        add(inputPanel, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(lihatButton, BorderLayout.SOUTH);

        tambahButton.addActionListener(e -> {
            String nama = namaField.getText().trim();
            String poli = (String) poliBox.getSelectedItem();
            if (!nama.isEmpty()) {
                antrian.tambahPasien(nama, poli);
                outputArea.setText("Pasien ditambahkan: " + nama + " (" + poli + ")");
                namaField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Nama tidak boleh kosong!");
            }
        });

        panggilButton.addActionListener(e -> {
            if (!antrian.isKosong()) {
                Pasien p = antrian.panggilPasien();
                outputArea.setText("Memanggil pasien:\n" + p);
            } else {
                outputArea.setText("Antrian kosong.");
            }
        });

        lihatButton.addActionListener(e -> {
            Queue<Pasien> daftar = antrian.getAntrian();
            if (daftar.isEmpty()) {
                outputArea.setText("Belum ada pasien dalam antrian.");
            } else {
                StringBuilder sb = new StringBuilder("Daftar Antrian:\n");
                for (Pasien p : daftar) {
                    sb.append(p).append("\n");
                }
                outputArea.setText(sb.toString());
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AntrianGUI().setVisible(true));
    }
}
