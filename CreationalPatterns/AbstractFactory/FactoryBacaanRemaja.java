public class FactoryBacaanRemaja implements AbstractFactoryBacaan {
    public Buku BuatBuku() {
        return new BukuRemaja();
    }
    public Majalah BuatMajalah() {
        return new MajalahRemaja();
    }
}
