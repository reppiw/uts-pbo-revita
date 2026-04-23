package jawaban1;

import java.util.ArrayList;

class Perusahaan {
    private ArrayList<Karyawan> daftarKaryawan = new ArrayList<>();

    private boolean isIdExist(String id) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    public void tambahKaryawan(Karyawan karyawan) {
        if (isIdExist(karyawan.getId())) {
            System.out.println("ID sudah ada! Tidak bisa menambahkan.");
        } else {
            daftarKaryawan.add(karyawan);
            System.out.println("Karyawan berhasil ditambahkan.");
        }
    }

    public void hapusKaryawan(String id) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(id)) {
                daftarKaryawan.remove(k);
                System.out.println("Karyawan berhasil dihapus.");
                return;
            }
        }
        System.out.println("ID tidak ditemukan!");
    }

    public void ubahPosisi(String id, String posisiBaru) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(id)) {
                k.setPosisi(posisiBaru);
                System.out.println("Posisi berhasil diubah.");
                return;
            }
        }
        System.out.println("ID tidak ditemukan!");
    }

    public void ubahGaji(String id, double gajiBaru) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(id)) {
                k.setGaji(gajiBaru);
                return;
            }
        }
        System.out.println("ID tidak ditemukan!");
    }

    public void tampilkanSemua() {
        if (daftarKaryawan.isEmpty()) {
            System.out.println("Belum ada karyawan.");
        } else {
            for (Karyawan k : daftarKaryawan) {
                k.tampilkan();
            }
        }
    }

    public double totalGaji() {
        double total = 0;
        for (Karyawan k : daftarKaryawan) {
            total += k.getGaji();
        }
        return total;
    }

    //cari karyawan berdasarkan nama
    public void cariNama(String nama) {
        boolean ditemukan = false;

        for (Karyawan k : daftarKaryawan) {
            if (k.getNama().equalsIgnoreCase(nama)) {
                k.tampilkan();
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Karyawan dengan nama tersebut tidak ditemukan.");
        }
    }

    //filter berdasarkan posisi
    public void filterPosisi(String posisi) {
        boolean ditemukan = false;

        for (Karyawan k : daftarKaryawan) {
            if (k.getPosisi().equalsIgnoreCase(posisi)) {
                k.tampilkan();
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Tidak ada karyawan dengan posisi tersebut.");
        }
    }
}