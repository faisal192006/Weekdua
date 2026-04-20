package bases;
public class Elektronik extends Produk {
    private String Garansi;

    public Elektronik(String nama, double harga, int stok) {
        super(nama, harga, stok);
        this.Garansi = Garansi;
    }
    public void tampilkanData() {
        super.tampilkanInfo();
        System.out.println("Garansi: " + Garansi);       
    }

    public void setGaransi(String Garansi) {
        this.Garansi = Garansi;
    }

}

