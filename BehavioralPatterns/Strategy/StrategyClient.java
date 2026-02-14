public class StrategyClient {
    public static void main(String[] args) {
        KatalogBacaan katalog = new KatalogBacaan();

        // Data bacaan (mengikuti domain Bridge: Buku/Majalah + Genre)
        katalog.Tambah(new Majalah(new Lansia()));
        katalog.Tambah(new Buku(new Dewasa()));
        katalog.Tambah(new Majalah(new Dewasa()));
        katalog.Tambah(new Buku(new Lansia()));

        // 1) Urut berdasarkan deskripsi A-Z
        katalog.SetStrategi(new UrutDeskripsiAZ());
        katalog.UrutkanDanTampilkan();

        // 2) Urut berdasarkan deskripsi Z-A
        katalog.SetStrategi(new UrutDeskripsiZA());
        katalog.UrutkanDanTampilkan();

        // 3) Urut berdasarkan jenis bacaan (Buku dulu), lalu A-Z
        katalog.SetStrategi(new UrutJenisBacaan());
        katalog.UrutkanDanTampilkan();
    }
}
