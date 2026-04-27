package bases;

public class Elektronik extends Produk {
    private int masaGaransi; // diperbaiki jadi int
    private String merek;
    private static final double PPN = 0.11;

    // constructor diperbaiki
    public Elektronik(String nama, String merek, double harga, int stok, int masaGaransi) {
        super(nama, harga, stok);
        this.masaGaransi = masaGaransi;
        this.merek = merek;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Masa Garansi: " + masaGaransi + " bulan");
        System.out.println("Merek: " + merek);
    }

    // method bantu (yang sebelumnya hilang)
    public double hitungTotalHarga(int jumlahBeli) {
        return getHarga() * jumlahBeli;
    }

    public double hitungPajak(int jumlahBeli) {
        return hitungTotalHarga(jumlahBeli) * PPN;
    }

    public double hitungHargaSetelahPajak(int jumlahBeli, double persenPajak) {
        return hitungTotalHarga(jumlahBeli) + (hitungTotalHarga(jumlahBeli) * persenPajak);
    }

    public void setGaransi(int masaGaransi) {
        this.masaGaransi = masaGaransi;
    }
}