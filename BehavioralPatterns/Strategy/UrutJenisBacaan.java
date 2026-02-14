import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class UrutJenisBacaan implements StrategiUrutBacaan {

    private int SkorJenis(Bacaan b) {
        String d = b.DeskripsiSingkat();
        if (d.startsWith("Buku")) return 0;
        if (d.startsWith("Majalah")) return 1;
        return 2;
    }

    @Override
    public void Urutkan(List<Bacaan> pDaftarBacaan) {
        Collections.sort(
            pDaftarBacaan,
            Comparator.comparingInt(this::SkorJenis).thenComparing(Bacaan::DeskripsiSingkat)
        );
    }

    @Override
    public String NamaStrategi() {
        return "Urut Jenis Bacaan (Buku dulu)";
    }
}
