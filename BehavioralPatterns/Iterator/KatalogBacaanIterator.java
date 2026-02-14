public class KatalogBacaanIterator implements IteratorBacaan {
    private final KatalogBacaan Katalog;
    private int IndexSaatIni = 0;

    public KatalogBacaanIterator(KatalogBacaan Katalog) {
        this.Katalog = Katalog;
    }

    @Override
    public boolean HasNext() {
        return IndexSaatIni < Katalog.Ukuran();
    }

    @Override
    public Bacaan Next() {
        Bacaan Item = Katalog.AmbilBacaan(IndexSaatIni);
        IndexSaatIni++;
        return Item;
    }
}
