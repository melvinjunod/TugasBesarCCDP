import java.util.ArrayList;
import java.util.List;

public class KatalogBacaan {
    private final List<Bacaan> DaftarBacaan;
    private StrategiUrutBacaan Strategi;

    public KatalogBacaan() {
        DaftarBacaan = new ArrayList<>();
    }

    public void Tambah(Bacaan pBacaan) {
        DaftarBacaan.add(pBacaan);
    }

    public void SetStrategi(StrategiUrutBacaan pStrategi) {
        Strategi = pStrategi;
    }

    public void TampilkanKatalog() {
        for (Bacaan b : DaftarBacaan) {
            System.out.println(b.DeskripsiSingkat());
        }
    }

    public void UrutkanDanTampilkan() {
        if (Strategi == null) {
            System.out.println("Strategi belum di-set.");
            return;
        }
        System.out.println("=== " + Strategi.NamaStrategi() + " ===");
        Strategi.Urutkan(DaftarBacaan);
        TampilkanKatalog();
        System.out.println();
    }
}
