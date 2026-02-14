public class EdisiSpesialDecorator extends BacaanDecorator {

    public EdisiSpesialDecorator(Bacaan pBacaan) {
        super(pBacaan);
    }

    @Override
    public String DeskripsiSingkat() {
        return super.DeskripsiSingkat() + " [Edisi Spesial]";
    }
}
