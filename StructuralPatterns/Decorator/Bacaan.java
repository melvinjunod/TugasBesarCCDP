public abstract class Bacaan {
    protected Genre Genre;

    public Bacaan(Genre pGenre) {
        Genre = pGenre;
    }

    public abstract String DeskripsiSingkat();
}
