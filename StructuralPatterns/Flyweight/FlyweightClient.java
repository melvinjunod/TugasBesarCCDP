public class FlyweightClient {
    public void main(String[] args) {
        // Ambil genre dari factory (akan di-cache / di-share)
        Genre Dewasa1 = GenreFactory.AmbilGenre("dewasa");
        Genre Dewasa2 = GenreFactory.AmbilGenre("Dewasa"); // sama, beda kapital

        System.out.println("Dewasa1 == Dewasa2 ? " + (Dewasa1 == Dewasa2));
        System.out.println("Hash Dewasa1: " + System.identityHashCode(Dewasa1));
        System.out.println("Hash Dewasa2: " + System.identityHashCode(Dewasa2));

        // Extrinsic state: jenis bacaan (Buku/Majalah) berbeda-beda,
        // tapi Genre (intrinsic) bisa dipakai bersama.
        Bacaan BukuDewasa = new Buku(Dewasa1);
        Bacaan MajalahLansia = new Majalah(GenreFactory.AmbilGenre("lansia"));

        System.out.println(BukuDewasa.DeskripsiSingkat());
        System.out.println(MajalahLansia.DeskripsiSingkat());

        // Bukti caching: walaupun kita minta berkali-kali, yang tersimpan tetap 2 (dewasa+lansia)
        for (int i = 0; i < 10; i++) {
            GenreFactory.AmbilGenre("dewasa");
            GenreFactory.AmbilGenre("lansia");
        }
        System.out.println("Jumlah genre tersimpan di cache: " + GenreFactory.JumlahGenreTersimpan());
    }
}
