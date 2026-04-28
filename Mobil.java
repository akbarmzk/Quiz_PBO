public class Mobil extends Kendaraan {
    private int jumlahPintu;
    private int kapasitasPenumpang;
    private String warna;

    public Mobil(String kodeKendaraan, double tarifSewa,
                 int jumlahPintu, int kapasitasPenumpang, String warna) {
        super(kodeKendaraan, "Mobil", tarifSewa);
        this.jumlahPintu = jumlahPintu;
        this.kapasitasPenumpang = kapasitasPenumpang;
        this.warna = warna;
    }

    public int getJumlahPintu() { return jumlahPintu; }
    public int getKapasitasPenumpang() { return kapasitasPenumpang; }
    public String getWarna() { return warna; }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Jumlah Pintu       : " + jumlahPintu);
        System.out.println("Kapasitas Penumpang: " + kapasitasPenumpang);
        System.out.println("Warna              : " + warna);
    }
}