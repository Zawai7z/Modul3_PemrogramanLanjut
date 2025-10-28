// === TUGAS 3 ===
// File: NeracaKeuangan.java

import java.util.ArrayList;
import java.util.Scanner;

class NeracaKeuangan {
    private int kredit;
    private int debit;

    public NeracaKeuangan(int kredit) {
        this.kredit = kredit;
        this.debit = kredit; // misal saldo awal sama dengan kredit
    }

    public int getKredit() {
        return kredit;
    }

    public int getDebit() {
        return debit;
    }

    public void display() {
        System.out.println("Kredit: " + kredit + " | Debit: " + debit);
    }

    public static void main(String[] args) {
        ArrayList<NeracaKeuangan> data = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        String ulang;

        do {
            System.out.print("Masukkan jumlah kredit baru: ");
            int kredit = scanner.nextInt();
            NeracaKeuangan nk = new NeracaKeuangan(kredit);
            data.add(nk);

            System.out.print("Tambah lagi? (y/n): ");
            ulang = scanner.next();
        } while (ulang.equalsIgnoreCase("y"));

        System.out.println("\n===== Semua Neraca Keuangan =====");
        for (NeracaKeuangan nk : data) {
            nk.display();
        }
    }
}
