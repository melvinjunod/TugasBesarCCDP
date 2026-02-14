public class SampulKerasDecorator extends BacaanDecorator {

    public SampulKerasDecorator(Bacaan pBacaan) {
        super(pBacaan);
    }

    @Override
    public String DeskripsiSingkat() {
        return super.DeskripsiSingkat() + " [Sampul Keras]";
    }
}
