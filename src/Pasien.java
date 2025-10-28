public class Pasien {
    private String nama;
    private int nomorAntrian;
    private String poli;

    public Pasien(String nama, int nomorAntrian, String poli) {
        this.nama = nama;
        this.nomorAntrian = nomorAntrian;
        this.poli = poli;
    }

    public String toString() {
        return "Antrian #" + nomorAntrian + " - " + nama + " (" + poli + ")";
    }
}
