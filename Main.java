import base.Produk;

public class Main {
    public static void main(String[] args) {
        Produk p = new Produk("Indomie Goreng", 5000, 100);

        System.out.println(p.getHarga());
        System.out.println(p.getNama());
        p.setHarga(10000);
        p.setStok(150);
        System.out.println(p.getHarga());
        System.out.println(p.getNama());
        System.out.println(p.getStok());
    }
}