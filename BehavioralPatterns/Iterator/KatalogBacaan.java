import java.util.ArrayList;
import java.util.List;

public class KatalogBacaan implements AggregateBacaan {
    private final List<Bacaan> DaftarBacaan = new ArrayList<>();

    public void TambahBacaan(Bacaan BacaanBaru) {
        DaftarBacaan.add(BacaanBaru);
    }

    protected Bacaan AmbilBacaan(int Index) {
        return DaftarBacaan.get(Index);
    }

    protected int Ukuran() {
        return DaftarBacaan.size();
    }

    @Override
    public IteratorBacaan BuatIterator() {
        return new KatalogBacaanIterator(this);
    }
}
