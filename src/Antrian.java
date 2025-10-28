import java.util.LinkedList;
import java.util.Queue;

public class Antrian {
    private Queue<Pasien> antrian = new LinkedList<>();
    private int nomorAntrian = 1;

    public void tambahPasien(String nama, String poli) {
        Pasien pasien = new Pasien(nama, nomorAntrian++, poli);
        antrian.add(pasien);
        System.out.println("Pasien ditambahkan: " + pasien);
    }

    public Pasien panggilPasien() {
        return antrian.poll();
    }

    public Queue<Pasien> getAntrian() {
        return antrian;
    }

    public boolean isKosong() {
        return antrian.isEmpty();
    }
}