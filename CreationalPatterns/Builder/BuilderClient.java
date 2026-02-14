public class BuilderClient {

    private volatile KatalogBuku KatalogBuku;

    public void main(String[] args) {
        KatalogBuku = new KatalogBuku.BuilderKatalogBuku("Buku Lebih Asyik")
                .SetJumlahHalaman(77)
                .SetPenulis("Budi Tulisbudi")
                .SetGenre("Remaja")
                .build();
        KatalogBuku.Judul();
        KatalogBuku.JumlahHalaman();
        KatalogBuku.Penulis();
        KatalogBuku.Genre();
    }
}
