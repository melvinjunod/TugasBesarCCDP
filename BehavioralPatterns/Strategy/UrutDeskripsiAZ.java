import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class UrutDeskripsiAZ implements StrategiUrutBacaan {

    @Override
    public void Urutkan(List<Bacaan> pDaftarBacaan) {
        Collections.sort(pDaftarBacaan, Comparator.comparing(Bacaan::DeskripsiSingkat));
    }

    @Override
    public String NamaStrategi() {
        return "Urut Deskripsi A-Z";
    }
}
