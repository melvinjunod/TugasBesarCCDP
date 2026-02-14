public abstract class Bacaan {
    protected Genre Genre;

    public Bacaan(Genre Genre) {
        this.Genre = Genre;
    }

    public abstract String DeskripsiSingkat();
}
