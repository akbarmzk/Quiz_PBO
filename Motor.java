public class Motor extends Kendaraan {
    private String tipeTransmisi;

    public Motor(String kodeKendaraan, double tarifSewa, String tipeTransmisi) {
        super(kodeKendaraan, "Motor", tarifSewa);
        this.tipeTransmisi = tipeTransmisi;
    }

    public String getTipeTransmisi() { return tipeTransmisi; }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Tipe Transmisi: " + tipeTransmisi);
    }
}