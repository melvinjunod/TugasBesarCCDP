public class BridgeClient {
    public void main(String[] args) {
        Bacaan BukuDewasa = new Buku(new Dewasa());
        Bacaan MajalahLansia = new Majalah(new Lansia());

        System.out.println(BukuDewasa.DeskripsiSingkat());
        System.out.println(MajalahLansia.DeskripsiSingkat());
    }
}
