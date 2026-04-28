public class Penyewa {
    private String namaPenyewa;
    private Kendaraan kendaraan;
    private String tanggalSewa;
    private int durasiSewa;
    private double jumlahBayar;

    public Penyewa(String namaPenyewa, Kendaraan kendaraan,
                   String tanggalSewa, int durasiSewa) {
        this.namaPenyewa = namaPenyewa;
        this.kendaraan = kendaraan;
        this.tanggalSewa = tanggalSewa;
        this.durasiSewa = durasiSewa;
        this.jumlahBayar = kendaraan.getTarifSewa() * durasiSewa;
    }

    public String getNamaPenyewa() { return namaPenyewa; }
    public Kendaraan getKendaraan() { return kendaraan; }
    public String getTanggalSewa() { return tanggalSewa; }
    public int getDurasiSewa() { return durasiSewa; }
    public double getJumlahBayar() { return jumlahBayar; }

    public void displayInfo() {
        System.out.println("===== DATA PENYEWA =====");
        System.out.println("Nama Penyewa : " + namaPenyewa);
        System.out.println("Tanggal Sewa : " + tanggalSewa);
        System.out.println("Durasi Sewa  : " + durasiSewa + " hari");
        System.out.println("Jumlah Bayar : Rp" + jumlahBayar);
        System.out.println("===== DATA KENDARAAN =====");
        kendaraan.displayInfo();
    }
}