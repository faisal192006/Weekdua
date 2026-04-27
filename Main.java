// import bases.Produk;
import bases.Elektronik;
import bases.Makanan;
public class Main {
    public static void main(String[] args) {
        
        Elektronik laptop = new Elektronik("Laptop Asus", "Asus", 850000, 10, 2);
        Elektronik hp = new Elektronik("HP Iphone", "iphone", 500000, 15, 2);
        Makanan Indomie = new Makanan("Indomie  Goreng", 35000, 100, "2023-12-31");
        Makanan roti = new Makanan("Sari roti", 4000, 500, "2023-10-15");

        // overriding satu nama unntuk semua
        System.out.println("---INFO PRODUK---");
        laptop.tampilkanInfo();
        hp.tampilkanInfo();
        Indomie.tampilkanInfo();
        roti.tampilkanInfo();

  
