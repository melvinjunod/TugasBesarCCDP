import java.util.ArrayList;
import java.util.List;

public class KoleksiBuku implements Bacaan {
    private List<Bacaan> DaftarBuku;
    private String NamaKoleksi;

    public KoleksiBuku(String pNamaKoleksi) {
        NamaKoleksi = pNamaKoleksi;
        DaftarBuku = new ArrayList<>();;
    }

    public void Tampil() {
        System.out.println("Koleksi bacaan '" + NamaKoleksi + "' terdiri dari buku-buku berikut: ");
        for (Bacaan Bacaan : DaftarBuku) {
            Bacaan.Tampil();
        }
    }

    public String Judul() {
        return NamaKoleksi;
    }

    public void UbahJudul(String pNamaKoleksi) {
        NamaKoleksi = pNamaKoleksi;
    }

    public void TambahBukuKeKoleksi(Bacaan pBacaan) {
        DaftarBuku.add(pBacaan);
    }
}
