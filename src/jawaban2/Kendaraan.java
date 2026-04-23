package jawaban2;

class Kendaraan {
    private String jenis;
    private int durasi;

    public Kendaraan(String jenis) {
        this.jenis = jenis;
    }

    public void setDurasi(int durasi) {
        if (durasi > 0) {
            this.durasi = durasi;
        } else {
            System.out.println("Durasi tidak valid, diset ke 1 jam");
            this.durasi = 1;
        }
    }

    public int getDurasi() {
        return durasi;
    }

    public String getJenis() {
        return jenis;
    }

    public double hitungBiaya(int durasi) {
        this.durasi = durasi;
        return hitungBiaya();
    }

    public double hitungBiaya(int jamMasuk, int jamKeluar) {
        int lama = jamKeluar - jamMasuk;
        if (lama <= 0) lama = 1;
        this.durasi = lama;
        return hitungBiaya();
    }

    public double hitungBiaya() {
        int tarifPerJam = 0;

        switch (jenis.toLowerCase()) {
            case "motor":
                tarifPerJam = 2000;
                break;
            case "mobil":
                tarifPerJam = 5000;
                break;
            case "truk":
                tarifPerJam = 10000;
                break;
            default:
                tarifPerJam = 3000;
        }

        double total = tarifPerJam * durasi;

        if (durasi > 5) {
            total *= 0.9;
        }

        return total;
    }

    public void tampilkanRingkasan(double totalBiaya) {
        System.out.println("-------------- HASIL PARKIR --------------");
        System.out.println("Jenis Kendaraan : " + jenis);
        System.out.println("Durasi          : " + durasi + " jam");

        if (durasi > 5) {
            System.out.println("Biaya           : Rp " + totalBiaya + " (diskon 10%)");
        } else {
            System.out.println("Biaya           : Rp " + totalBiaya);
        }
        System.out.println("------------------------------------------");
    }
}
