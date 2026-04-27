package bases;

public class Makanan extends Produk {
    private String tanggalKadaluarsa;
    private String kategori;

    // constructor diperbaiki
    public Makanan(String nama, double harga, int stok, String tanggalKadaluarsa) {
        super(nama, harga, stok);
        this.tanggalKadaluarsa = tanggalKadaluarsa;
        this.kategori = kategori;
    }

    public void tampilkanData() {
        super.tampilkanInfo();
        System.out.println("Tanggal Kadaluarsa: " + tanggalKadaluarsa);
        System.out.println("Kategori: " + kategori);
    }

    public void setTanggalKadaluarsa(String tanggalKadaluarsa) {
        this.tanggalKadaluarsa = tanggalKadaluarsa;
    }
}