package jawaban1;

class Karyawan {
    private String id;
    private String nama;
    private String posisi;
    private double gaji;

    public Karyawan(String id, String nama, String posisi, double gaji) {
        this.id = id;
        this.nama = nama;
        this.posisi = posisi;

        if (gaji >= 0) {
            this.gaji = gaji;
        } else {
            System.out.println("Gaji tidak boleh negatif, diset ke 0");
            this.gaji = 0;
        }
    }

    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getPosisi() { return posisi; }
    public double getGaji() { return gaji; }

    public void setPosisi(String posisi) {
        this.posisi = posisi;
    }

    public void setGaji(double gaji) {
        if (gaji >= 0) {
            this.gaji = gaji;
        } else {
            System.out.println("Gaji tidak boleh negatif!");
        }
    }

    public void tampilkan() {
        System.out.println("ID: " + id + ", Nama: " + nama +
                ", Posisi: " + posisi + ", Gaji: " + gaji);
    }
}
