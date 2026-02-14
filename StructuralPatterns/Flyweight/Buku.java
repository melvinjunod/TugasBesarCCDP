public class Buku extends Bacaan {
    public Buku(Genre Genre) {
        super(Genre);
    }

    @Override
    public String DeskripsiSingkat() {
        return "Buku untuk " + Genre.NamaGenre();
    }
}
