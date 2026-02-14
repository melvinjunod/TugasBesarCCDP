public class PermintaanPinjam {
    private final Anggota anggota;
    private final Bacaan bacaan;
    private final int jumlah;

    public PermintaanPinjam(Anggota anggota, Bacaan bacaan, int jumlah) {
        this.anggota = anggota;
        this.bacaan = bacaan;
        this.jumlah = jumlah;
    }

    public Anggota Anggota() {
        return anggota;
    }

    public Bacaan Bacaan() {
        return bacaan;
    }

    public int Jumlah() {
        return jumlah;
    }
}
