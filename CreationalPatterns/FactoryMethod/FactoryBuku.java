public class FactoryBuku {
    public Buku BuatBuku(String NamaBuku) {
        if(NamaBuku.equalsIgnoreCase("anakanak")) {
            return new BukuAnakAnak();
        }
        else if(NamaBuku.equalsIgnoreCase("remaja")) {
            return new BukuRemaja();
        }
        return null;
    }
}
