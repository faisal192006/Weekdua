import bases.Produk;
import bases.Elektronik;
import bases.Makanan;
public class Main {
    public static void main(String[] args) {
        Elektronik e = new Elektronik("mesin cuci", 15000000, 10);

        e.setGaransi("12");
        e.tampilkanData();
    }
}
