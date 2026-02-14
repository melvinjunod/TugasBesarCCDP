public class IteratorClient {
    public static void main(String[] args) {
        // Domain: katalog bacaan yang berisi berbagai Bacaan (Buku/Majalah)
        KatalogBacaan Katalog = new KatalogBacaan();

        Genre Dewasa = new Dewasa();
        Genre Lansia = new Lansia();

        Katalog.TambahBacaan(new Buku(Dewasa));
        Katalog.TambahBacaan(new Majalah(Lansia));
        Katalog.TambahBacaan(new Buku(Lansia));
        Katalog.TambahBacaan(new Majalah(Dewasa));

        // Iterasi tanpa membuka struktur internal list (pakai Iterator)
        IteratorBacaan Iterator = Katalog.BuatIterator();
        System.out.println("Isi katalog bacaan:");
        while (Iterator.HasNext()) {
            Bacaan Item = Iterator.Next();
            System.out.println("- " + Item.DeskripsiSingkat());
        }
    }
}
