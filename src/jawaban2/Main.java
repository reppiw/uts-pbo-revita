package jawaban2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int totalKendaraan = 0;
        double totalPendapatan = 0;
        char lanjut = 'y';

        System.out.println("-------------- PARKIRCHAN --------------");

        do {
            System.out.print("\nJenis Kendaraan [Motor/Mobil/Truk] : ");
            String jenis = input.nextLine();

            Kendaraan k = new Kendaraan(jenis);

            System.out.print("Metode Input [Manual/Waktu]        : ");
            String metode = input.nextLine();

            double biaya = 0;
            boolean valid = true;

            if (metode.equalsIgnoreCase("manual")) {
                System.out.print("Durasi Parkir (jam)                : ");
                int durasi = input.nextInt();
                input.nextLine();

                biaya = k.hitungBiaya(durasi);

            } else if (metode.equalsIgnoreCase("waktu")) {
                System.out.print("Jam Masuk                          : ");
                int masuk = input.nextInt();

                System.out.print("Jam Keluar                         : ");
                int keluar = input.nextInt();
                input.nextLine();

                biaya = k.hitungBiaya(masuk, keluar);

            } else {
                System.out.println("Metode tidak valid!");
                valid = false;
            }

            if (valid) {
                k.tampilkanRingkasan(biaya);
                totalKendaraan++;
                totalPendapatan += biaya;
            }

            System.out.print("\nTambah kendaraan lagi? (y/n): ");
            lanjut = input.next().charAt(0);
            input.nextLine();

        } while (lanjut == 'y' || lanjut == 'Y');

        System.out.println("\n--------------------------------------------");
        System.out.println("             LAPORAN AKHIR           ");
        System.out.println("--------------------------------------------");
        System.out.println("Total Kendaraan : " + totalKendaraan);
        System.out.println("Total Pendapatan: Rp " + totalPendapatan);
        System.out.println("--------------------------------------------");

        System.out.println("\nTerima kasih sudah menggunakan ParkirChan 🙌");

        input.close();
    }
}