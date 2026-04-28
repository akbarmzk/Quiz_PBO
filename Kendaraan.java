public class Kendaraan {
    private String kodeKendaraan;
    private String jenisKendaraan;
    private double tarifSewa;

    public Kendaraan(String kodeKendaraan, String jenisKendaraan, double tarifSewa) {
        this.kodeKendaraan = kodeKendaraan;
        this.jenisKendaraan = jenisKendaraan;
        this.tarifSewa = tarifSewa;
    }

    public String getKodeKendaraan() { return kodeKendaraan; }
    public String getJenisKendaraan() { return jenisKendaraan; }
    public double getTarifSewa() { return tarifSewa; }

    public void displayInfo() {
        System.out.println("Kode Kendaraan : " + kodeKendaraan);
        System.out.println("Jenis Kendaraan: " + jenisKendaraan);
        System.out.println("Tarif Sewa     : Rp" + tarifSewa);
    }
}