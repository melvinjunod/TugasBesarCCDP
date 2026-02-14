import java.util.Arrays;

public class KoleksiBuku {
    private Buku[] DaftarBuku;
    private String NamaKoleksi;

    public KoleksiBuku(Buku[] pDaftarBuku, String pNamaKoleksi) {
        DaftarBuku = pDaftarBuku;
        NamaKoleksi = pNamaKoleksi;
    }

    public void DaftarKoleksi() {
        int i;
        for(i = 0; i < DaftarBuku.length; i++) {
            System.out.println(DaftarBuku[i].Judul());
        }
    }

    public String NamaKoleksi() {
        return NamaKoleksi;
    }

    public void UbahNamaKoleksi(String pNamaKoleksi) {
        NamaKoleksi = pNamaKoleksi;
    }

    public void TambahBukuKeKoleksi(Buku pBuku) {
        Buku[] DaftarBukuBaru = Arrays.copyOf(DaftarBuku, DaftarBuku.length + 1);
        DaftarBukuBaru[DaftarBukuBaru.length - 1] = pBuku;
        DaftarBuku = DaftarBukuBaru;
    }

    public KoleksiBuku salinKoleksi() {
        KoleksiBuku SalinanKoleksiBuku = new KoleksiBuku(DaftarBuku, NamaKoleksi);
        return SalinanKoleksiBuku;
    }
}
