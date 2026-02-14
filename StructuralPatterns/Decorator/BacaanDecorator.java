public abstract class BacaanDecorator extends Bacaan {
    protected Bacaan BacaanDasar;

    public BacaanDecorator(Bacaan pBacaan) {
        super(pBacaan.Genre);
        BacaanDasar = pBacaan;
    }

    @Override
    public String DeskripsiSingkat() {
        return BacaanDasar.DeskripsiSingkat();
    }
}
