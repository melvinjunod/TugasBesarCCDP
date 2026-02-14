public class DecoratorClient {
    public static void main(String[] args) {
        // Bacaan dasar (tanpa dekorasi)
        Bacaan BukuDewasa = new Buku(new Dewasa());
        System.out.println(BukuDewasa.DeskripsiSingkat());

        // Tambah fitur tanpa ubah class Buku/Majalah
        Bacaan BukuDewasaSampulKeras = new SampulKerasDecorator(BukuDewasa);
        System.out.println(BukuDewasaSampulKeras.DeskripsiSingkat());

        // Dekorator bisa ditumpuk (stacking)
        Bacaan BukuDewasaSampulKerasEdisiSpesial =
                new EdisiSpesialDecorator(new SampulKerasDecorator(new Buku(new Dewasa())));
        System.out.println(BukuDewasaSampulKerasEdisiSpesial.DeskripsiSingkat());

        // Contoh untuk Majalah Lansia
        Bacaan MajalahLansia = new Majalah(new Lansia());
        Bacaan MajalahLansiaEdisiSpesial = new EdisiSpesialDecorator(MajalahLansia);
        System.out.println(MajalahLansiaEdisiSpesial.DeskripsiSingkat());
    }
}
