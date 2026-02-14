public class Buku implements Bacaan {
    private final String sJudul;
    private int iStok;

    public Buku(String judul, int stok) {
        this.sJudul = judul;
        this.iStok = stok;
    }

    @Override
    public String Judul() {
        return sJudul;
    }

    @Override
    public int Stok() {
        return iStok;
    }

    @Override
    public void KurangiStok(int jumlah) {
        if (jumlah <= 0) return;
        if (iStok >= jumlah) {
            iStok -= jumlah;
        }
    }
}
