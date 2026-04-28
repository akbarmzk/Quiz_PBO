public class Main {
    public static void main(String[] args) {
        Mobil mobil1 = new Mobil("M001", 300000, 4, 5, "Hitam");
        Motor motor1 = new Motor("MT001", 100000, "Matic");

        Penyewa penyewa1 = new Penyewa("Budi", mobil1, "2026-04-28", 3);
        Penyewa penyewa2 = new Penyewa("Siti", motor1, "2026-04-28", 2);

        penyewa1.displayInfo();
        System.out.println();
        penyewa2.displayInfo();
    }
}