package jawaban1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Perusahaan perusahaan = new Perusahaan();

        int pilihan;

        do {
            System.out.println("\n--- SISTEM MANAJEMEN KARYAWAN ---");
            System.out.println("1. Tambah Karyawan");
            System.out.println("2. Hapus Karyawan");
            System.out.println("3. Ubah Posisi");
            System.out.println("4. Ubah Gaji");
            System.out.println("5. Tampilkan Semua Karyawan");
            System.out.println("6. Cari Karyawan (Nama)");
            System.out.println("7. Filter Berdasarkan Posisi");
            System.out.println("8. Keluar");
            System.out.print("Masukkan pilihan: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan ID: ");
                    String id = input.nextLine();

                    System.out.print("Masukkan Nama: ");
                    String nama = input.nextLine();

                    System.out.print("Masukkan Posisi: ");
                    String posisi = input.nextLine();

                    System.out.print("Masukkan Gaji: ");
                    double gaji = input.nextDouble();

                    perusahaan.tambahKaryawan(new Karyawan(id, nama, posisi, gaji));
                    break;

                case 2:
                    System.out.print("Masukkan ID karyawan yang akan dihapus: ");
                    String idHapus = input.nextLine();
                    perusahaan.hapusKaryawan(idHapus);
                    break;

                case 3:
                    System.out.print("Masukkan ID karyawan: ");
                    String idPosisi = input.nextLine();

                    System.out.print("Masukkan posisi baru: ");
                    String posisiBaru = input.nextLine();

                    perusahaan.ubahPosisi(idPosisi, posisiBaru);
                    break;

                case 4:
                    System.out.print("Masukkan ID karyawan: ");
                    String idGaji = input.nextLine();

                    System.out.print("Masukkan gaji baru: ");
                    double gajiBaru = input.nextDouble();

                    perusahaan.ubahGaji(idGaji, gajiBaru);
                    break;

                case 5:
                    perusahaan.tampilkanSemua();
                    break;

                case 6:
                    System.out.print("Masukkan nama yang dicari: ");
                    String namaCari = input.nextLine();
                    perusahaan.cariNama(namaCari);
                    break;

                case 7:
                    System.out.print("Masukkan posisi yang ingin difilter: ");
                    String posisiFilter = input.nextLine();
                    perusahaan.filterPosisi(posisiFilter);
                    break;

                case 8:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 8);

        input.close();
    }
}
