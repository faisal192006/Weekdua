package bases;

public class Produk {
    private String nama;
    private double harga;
    private int stok;

    // constructor
    public Produk(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    
    }
 public double getHarga() {
            return harga;
        }

        public String getNama() {
            return nama;
        }

        public int getStok() {
            return stok;
        }
        public void setHarga(double harga) {
            this.harga = harga;
        }
        public void setStok(int stok) {
            this.stok = stok;
        }


    public void kurangiStok(int jumlah) {
        if (jumlah > stok) {
            System.out.println("melebihi stok yang tersedia");
        } else {
            this.stok -= jumlah;
        }
    }
    public void tampilkanInfo() {
        System.out.println("Nama Produk: " + nama);
        System.out.println("Harga: " + harga);
        System.out.println("Stok: " + stok);
        System.out.println("---------------------------");
        
    }
}