public class FactoryMethodClient {
    public static void main(String[] args) {
        FactoryBuku FactoryBuku = new FactoryBuku();

        Buku BukuAsyik = FactoryBuku.BuatBuku("anakanak");
        Buku BukuLebihAsyik = FactoryBuku.BuatBuku("remaja");

        BukuAsyik.Deskripsi();
        BukuLebihAsyik.Deskripsi();
    }
}
