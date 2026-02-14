public class FactoryBacaanAnakAnak implements AbstractFactoryBacaan {
    public Buku BuatBuku() {
        return new BukuAnakAnak();
    }
    public Majalah BuatMajalah() {
        return new MajalahAnakAnak();
    }
}
